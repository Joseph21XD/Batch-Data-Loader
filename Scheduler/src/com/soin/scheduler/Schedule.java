package com.enigma.scheduler;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.locks.ReentrantLock;

import org.apache.log4j.Logger;

import com.enigma.boUtilities.Config;
import com.enigma.boUtilities.Utilities;
import com.enigma.data.Factura;
import com.enigma.data.LoginRequest;
import com.enigma.data.LoginToken;

public class Schedule {

    public static String template;
    public static String exportTemplate;
    private static final Logger logger = Logger.getLogger(Schedule.class.getName());
    private static final ReentrantLock exportLock = new ReentrantLock();

    public static boolean init() {
        try {
            template = Utilities.readTemplateFile("scheduleTemplate.json");
            exportTemplate = Utilities.readTemplateFile("exportTemplate.json");
            return true;
        } catch (IOException e) {
            logger.error("Error loading scheduler configuration", e);
        }
        return false;
    }

    public static int scheduleBill(Factura factura, LoginToken token) {
        if (token != null && template != null) {
            int reportId = ScheduleController.getDocumentId(Config.WEBI_REPORTNAME, Config.WEBI_ENDPOINT, token);
            String jsonRequest = String.format(template, Config.WEBI_REPORTNAME, Config.WEBI_FILETYPE,
                    factura.getClaveHacienda(), Config.DIRECTORIO_PDF, "psFACTURA", "psFACTURA", factura.getBill_no());
            logger.debug(jsonRequest);
            int scheduleId = ScheduleController.schedule(reportId, jsonRequest, Config.WEBI_ENDPOINT, token);
            if (scheduleId != 0) {
                return scheduleId;
            }
        }
        return 0;
    }

    public static boolean exportBill(Factura factura, LoginToken token) {
        exportLock.lock();
        try {
            if (token == null || exportTemplate == null) {
                logger.warn("Token or Template is null. Cannot export PDF.");
                return false;
            }
            String jsonRequest = String.format(exportTemplate, "psFACTURA", "psFACTURA", factura.getBill_no());
            int reportId = ScheduleController.getDocumentId(Config.WEBI_REPORTNAME, Config.WEBI_ENDPOINT, token);
            int status = ScheduleController.setParameters(reportId, Config.WEBI_ENDPOINT, jsonRequest, token);

            if (status != 200) {
                logger.warn("Set parameters failed. Status: " + status);
                return false;
            }

            ByteArrayOutputStream baos = ScheduleController.getStreamPDF(reportId, Config.WEBI_ENDPOINT, token);
            if (baos == null || baos.size() == 0) {
                logger.warn("PDF stream is empty.");
                return false;
            }

            String safeFilename = factura.getClaveHacienda().replaceAll("[^a-zA-Z0-9\\-_.]", "_") + ".pdf";
            File targetFile = new File(Config.DIRECTORIO_PDF + safeFilename);

            try (OutputStream outStream = new FileOutputStream(targetFile)) {
                outStream.write(baos.toByteArray());
                logger.info("PDF exported successfully: " + targetFile.getAbsolutePath());
            }

            return true;
        } catch (Exception e) {
            logger.error("Error exporting bill to PDF", e);
            return false; 
        } finally {
            exportLock.unlock();
        }
    }

    public static boolean closeConnectionBOE(LoginToken token) {
        try {
            return LoginController.logoff(token, Config.WEBI_ENDPOINT);
        } catch (Exception e) {
            logger.error("Error closing connection", e);
        }
        return false;
    }

    public static LoginToken connectionBOE() {
        logger.debug("Open connection");
        try {
            // Log onto Enterprise and serialize the Enterprise Session.
            LoginRequest loginRequest = new LoginRequest(Config.WEBI_USERNAME, Config.WEBI_PASSWORD,
                    Config.WEBI_AUTHTYPE);
            LoginToken token = LoginController.login(loginRequest, Config.WEBI_ENDPOINT);
            return token;
        } catch (Exception e) {
            logger.error("Error opening connection", e);
        }
        return null;
    }

    public static String checkSchedule(Factura fact, LoginToken token) {
        if (token != null && template != null) {
            int reportId = ScheduleController.getDocumentId(Config.WEBI_REPORTNAME, Config.WEBI_ENDPOINT, token);
            return ScheduleController.getSchedule(reportId, fact.getScheduleId(), Config.WEBI_ENDPOINT, token);
        }
        return null;
    }
}
