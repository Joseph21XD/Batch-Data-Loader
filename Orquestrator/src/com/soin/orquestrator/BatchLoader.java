package com.enigma.orquestrator;

import java.util.List;

import org.apache.log4j.Logger;

import com.enigma.dbConnectionManager.DBConnectionManager;
import com.enigma.dbConnectionManager.QueryRepository;
import com.enigma.data.Factura;
import com.enigma.boUtilities.Semaphore;

public class BatchLoader implements Runnable {

    private static final Logger logger = Logger.getLogger(BatchLoader.class);
    private int waitTime;

    public BatchLoader(int waitTime) {
        this.waitTime = waitTime;
    }

    @Override
    public void run() {
        try {
            while (!Semaphore.semaphoreActionStop) {
                if (BillRepository.isEmpty()) {
                    List<Factura> newBills = QueryRepository.getFacturas();
                    for (Factura factura : newBills) {
                        BillRepository.put(factura);
                    }
                }
                Thread.sleep(waitTime);
            }
        } catch (Exception e) {
            logger.info("Batch Loader Interrupted");
        }
        BillRepository.stop();
        DBConnectionManager.shutdown();
        logger.info("Batch Loader Stopped");
    }

}
