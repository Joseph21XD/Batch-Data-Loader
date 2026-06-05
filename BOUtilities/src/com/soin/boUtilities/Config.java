package com.enigma.boUtilities;

import java.util.ResourceBundle;

import org.apache.log4j.Logger;

public class Config {

    public static String DB_INSTANCIA;
    public static String DB_HOST;
    public static String DB_PUERTO;
    public static String DB_USERNAME;
    public static String DB_PASSWORD;
    public static String JDBC_URL;

    public static String DIRECTORIO_PDF;
    public static String DIRECTORIO_XML;
    public static String DIRECTORIO_SEMAFORO;

    public static int REPO_SIZE;
    public static int THREADS_CANT;
    public static int LOADER_DELAY;
    public static int BILLS_DELAY;
    public static int SEMAPHORE_DELAY;

    public static String EMAIL_HOST;
    public static String EMAIL_USERNAME;
    public static String EMAIL_PASSWORD;
    public static String EMAIL_ID;
    public static String EMAIL_PORT;
    public static String EMAIL_FROM;
    public static String EMAIL_SENDER;
    public static String EMAIL_SUBJECT;

    public static String WS_ENDPOINT;
    public static String WS_REQUIRE_PDF;

    public static String WEBI_USERNAME;
    public static String WEBI_PASSWORD;
    public static String WEBI_CMSNAME;
    public static String WEBI_AUTHTYPE;
    public static String WEBI_REPORTNAME;
    public static String WEBI_ENDPOINT;
    public static String WEBI_FILETYPE;

    public static boolean isLoad=false;
    

    private static final Logger logger = Logger.getLogger(Config.class.getName());

    public static boolean load() {
        try {
            if(!isLoad){
            ResourceBundle bundle = ResourceBundle.getBundle("application");
            DB_INSTANCIA = bundle.getString("brm.db.instancia");
            DB_PUERTO = bundle.getString("brm.db.port");
            DB_USERNAME = bundle.getString("brm.db.username");
            DB_PASSWORD = bundle.getString("brm.db.password");
            DB_HOST = bundle.getString("brm.db.ip");

            DIRECTORIO_PDF = bundle.getString("directory.pdf.output");
            DIRECTORIO_XML = bundle.getString("directory.xml.output");
            DIRECTORIO_SEMAFORO = bundle.getString("directory.semaphore.input");

            REPO_SIZE = Integer.parseInt(bundle.getString("orquestrator.repo.size"));
            THREADS_CANT = Integer.parseInt(bundle.getString("orquestrator.threads.cant"));
            LOADER_DELAY = Integer.parseInt(bundle.getString("orquestrator.loader.delay"));
            BILLS_DELAY = Integer.parseInt(bundle.getString("orquestrator.bills.delay"));
            SEMAPHORE_DELAY = Integer.parseInt(bundle.getString("orquestrator.semaphore.delay"));

            EMAIL_HOST = bundle.getString("email.dispatcher.exchange.server.ip");
            EMAIL_USERNAME = bundle.getString("email.dispatcher.exchange.server.username");
            EMAIL_PASSWORD = bundle.getString("email.dispatcher.exchange.server.password");
            EMAIL_ID = bundle.getString("email.dispatcher.exchange.server.id");
            EMAIL_PORT = bundle.getString("email.dispatcher.exchange.server.port");
            EMAIL_FROM = bundle.getString("email.dispatcher.exchange.server.from");
            EMAIL_SENDER = bundle.getString("email.dispatcher.exchange.server.sender");
            EMAIL_SUBJECT = bundle.getString("email.dispatcher.email.subject");

            WS_ENDPOINT = bundle.getString("fisco.webservice.url");
            WS_REQUIRE_PDF = bundle.getString("fisco.webservice.requierePDF");

            WEBI_USERNAME = bundle.getString("webi.server.user");
            WEBI_PASSWORD = bundle.getString("webi.server.password");
            WEBI_CMSNAME = bundle.getString("webi.server.cmsName");
            WEBI_AUTHTYPE = bundle.getString("webi.server.authType");
            WEBI_REPORTNAME = bundle.getString("webi.reportName");
            WEBI_ENDPOINT = bundle.getString("webi.endpoint");
            WEBI_FILETYPE = bundle.getString("webi.fileType");
            logger.info("config file loader");
            isLoad=true;
            }
            return true;
        } catch (Exception e) {
            logger.error("Error, config file loading",e);
            return false;
        }
    }

}
