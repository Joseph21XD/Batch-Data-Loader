package com.enigma.boUtilities;

import java.io.File;
import org.apache.log4j.Logger;

public class Semaphore extends Thread {

    public static boolean run = true;
    private static final Logger logger = Logger.getLogger(Semaphore.class.getName());
    private final File semaphoreStop = new File(Config.DIRECTORIO_SEMAFORO + "semaphore.stop");
    private final File semaphoreCheck = new File(Config.DIRECTORIO_SEMAFORO + "semaphore.check");
    public static boolean semaphoreActionStop=false;
    
    public void run() {
        try {
            while (run) {
                if (semaphoreStop.exists()) {
                    semaphoreStop.delete();
                    logger.info("semaphore.stop file found, stopping execution.");
                    semaphoreActionStop=true;
                    return;
                }
                if (semaphoreCheck.exists()) {
                    semaphoreCheck.delete();
                }
                Thread.sleep(Config.SEMAPHORE_DELAY);
            }
        } catch (InterruptedException ex) {
            logger.error("Semaphore thread interrupted", ex);
        }
    }
}