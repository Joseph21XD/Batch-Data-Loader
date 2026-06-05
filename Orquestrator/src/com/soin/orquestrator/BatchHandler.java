package com.enigma.orquestrator;

import org.apache.log4j.Logger;

import com.enigma.boUtilities.Semaphore;
import com.enigma.boUtilities.Utilities;
import com.enigma.data.Factura;
import com.enigma.data.LoginToken;
import com.enigma.data.Status;
import com.enigma.dbConnectionManager.QueryRepository;
import com.enigma.emailDispatch.EmailDispatch;
import com.enigma.scheduler.Schedule;
import com.enigma.wsConsumer.WSConnection;
import com.enigma.wsConsumer.WSRequest;
import com.enigma.wsConsumer.WSResponse;

public class BatchHandler implements Runnable {

    private static final Logger logger = Logger.getLogger(BatchHandler.class.getName());

    Pipeline pipeline = new Pipeline()
            .addStep(BatchHandler::wsNode)
            .addStep(BatchHandler::exportNode)
            .addStep(BatchHandler::emailNode);

    @Override
    public void run() {
        boolean estado = false;
        String batchId;
        logger.info("Thread - " + Thread.currentThread().getId() + " running");
        while (!Semaphore.semaphoreActionStop) {
            Factura fact = BillRepository.take();
            batchId = fact.getPoid();
            logger.debug("Repository extract " + fact);
            if (!"terminate".equals(batchId)) {
                logger.info("Processing: " + fact.getPoid());
                estado = pipeline.execute(fact);
                if (estado) {
                    fact.setStatus(Status.FINALIZADO);
                    logger.info("Factura " + fact.getPoid() + " procesada correctamente");
                }
                QueryRepository.updateEstado(fact);
            } else {
                logger.info("Thread - " + Thread.currentThread().getId() + " End signal received.");
                return;
            }
        }
        logger.info("Thread - " + Thread.currentThread().getId() + " finished.");
    }

    public static boolean wsNode(Factura fact) {
        if (fact.getStatus().getValor() > 2)
            return true;
        logger.info("WS Fisco for bill " + fact.getPoid());
        // WSRequest request = new WSRequest(1, "01", fact.getPoid() + " 0", 1, 2);
        // Mock
        WSRequest request = new WSRequest(0, "01", "339828263902131252 0", 1, 2);

        WSResponse response = WSConnection.getFactura(request);
        if (response != null) {
            // Mock
            response.getListaObjetos().get(0).setClave("50611082500400004213900290094010" + fact.getPoid());

            boolean estado = WSConnection.generarXml(response);
            if (estado) {
                fact.setClaveHacienda(response.getListaObjetos().get(0).getClave());
                fact.setSecuenciaHacienda(response.getListaObjetos().get(0).getConsecutivo());
                fact.setFechaHacienda(Utilities.formatDate(response.getListaObjetos().get(0).getFecha()));
                estado = QueryRepository.updateHacienda(fact);
                if (estado)
                    return true;
            }
        }
        logger.warn("bill " + fact.getPoid() + ": error in WSfisco node");
        fact.setStatus(Status.ERROR_FISCO);
        return false;
    }

    public static boolean exportNode(Factura fact) {
        if (fact.getStatus().getValor() > 3)
            return true;
        logger.info("Scheduler for bill" + fact.getPoid());
        LoginToken token = Schedule.connectionBOE();
        if (token != null) {
            boolean estado = Schedule.exportBill(fact, token);
            Schedule.closeConnectionBOE(token);
            if(estado){
                return true;
            }
        }
        logger.warn("bill " + fact.getPoid() + ": error in schedule node");
        fact.setStatus(Status.ERROR_CAL);
        return false;
    }

    public static boolean scheduleNode(Factura fact) {
        if (fact.getStatus().getValor() > 3)
            return true;
        logger.info("Scheduler for bill" + fact.getPoid());
        LoginToken token = Schedule.connectionBOE();
        if (token != null) {
            int estado = Schedule.scheduleBill(fact, token);
            Schedule.closeConnectionBOE(token);
            if (estado != 0) {
                fact.setScheduleId(estado);
                QueryRepository.updateScheduleId(fact);
                return true;
            }

        }
        logger.warn("bill " + fact.getPoid() + ": error in schedule node");
        fact.setStatus(Status.ERROR_CAL);
        return false;

    }

    public static boolean checkScheduleNode(Factura fact) {
        if (fact.getStatus().getValor() > 4)
            return true;
        fact.setStatus(Status.ERROR_MAIL);
        try {
            Thread.sleep(5000);
            logger.info("Checking scheduled bill...");
            LoginToken token = Schedule.connectionBOE();
            if (token != null) {
                String estado = Schedule.checkSchedule(fact, token);
                Schedule.closeConnectionBOE(token);
                switch (estado) {
                    case "Running":
                    case "Completed":
                    case "Pending":
                        return true;
                    case "Failed":
                    case "Paused":
                        fact.setStatus(Status.ERROR_CAL);
                        return false;
                    default:
                        return false;
                }

            }

        } catch (InterruptedException e) {
            logger.error("Error in thread wait");
        }
        return false;
    }

    public static boolean emailNode(Factura fact) {
        try {
            if (Utilities.checkFiles(fact)) {
                if (fact.getStatus().getValor() > 4)
                    return true;
                // mock
                //fact.setEmail("jramirezb@yopmail.com");
                boolean estado = EmailDispatch.sendBill(fact);
                if (estado) {
                    return true;
                }
                logger.warn("bill " + fact.getPoid() + ": error in mail node");
            } else {
                logger.warn("bill " + fact.getPoid() + ": is still scheduling...");
            }
            fact.setStatus(Status.ERROR_MAIL);
        } catch (Exception e) {
        }
        return false;
    }

}
