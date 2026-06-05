package com.enigma.orquestrator;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

import com.enigma.boUtilities.Config;
import com.enigma.boUtilities.Semaphore;
import com.enigma.dbConnectionManager.QueryRepository;
import com.enigma.emailDispatch.EmailFactory;
import com.enigma.scheduler.Schedule;
import com.enigma.wsConsumer.WSConnection;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        PropertyConfigurator.configure("log4j.properties");
        logger.debug("Hola Orquestrator");

        logger.info("Starting process...");

        if (!Config.load()) {
            logger.error("Error while loading configuration, finishing execution.");
            System.exit(-1);
        }

        // Inicializar clases thread safe
        WSConnection.init(Config.WS_ENDPOINT,Config.DIRECTORIO_XML);
        Schedule.init();
        EmailFactory.init(Config.EMAIL_HOST, Config.EMAIL_PORT, Config.EMAIL_FROM, Config.EMAIL_USERNAME,Config.EMAIL_PASSWORD,Config.DIRECTORIO_PDF,Config.DIRECTORIO_XML);
        QueryRepository.init(Config.BILLS_DELAY);
        

        // Inicializar Repositorio
        logger.info("Initializing batch repositories...");
        BillRepository.initialize(Config.REPO_SIZE, Config.THREADS_CANT);
        logger.info("Batch repositories initialized.");

        // Inicializar Loader
        logger.info("Initializing batch loader...");
        BatchLoader bl = new BatchLoader(Config.LOADER_DELAY);
        Thread blThread = new Thread(bl);
        blThread.start();
        logger.info("Batch loader initialized.");

        // Inicializar BatchHandlerManaeger
        logger.info("Initializing batch handler manager...");
        BatchHandlerManager bhm = new BatchHandlerManager(Config.THREADS_CANT);
        Thread bhmThread = new Thread(bhm);
        bhmThread.start();
        logger.info("Batch Handler Manager initialized.");

        // Inicializar Semaphore
        Semaphore semaphore = new Semaphore();
        logger.info("Semaphore initializing.");
        semaphore.start();
        logger.info("Semaphore initialized.");

        try {
            blThread.join();
            Semaphore.run = false;
            semaphore.join();
            bhmThread.join();
            logger.info("Process Stopped...");
            System.exit(0);
        } catch (InterruptedException ex) {
            logger.error(null, ex);
        } 
    }
}
