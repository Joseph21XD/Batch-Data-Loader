package com.enigma.orquestrator;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.apache.log4j.Logger;


public class BatchHandlerManager implements Runnable {

    private static final Logger logger = Logger.getLogger(BatchHandlerManager.class);
    private final int totalThreads;

    public BatchHandlerManager(int totalThreads) {
        this.totalThreads = totalThreads;
    }

    @Override
    public void run() {
        logger.info("Running batch handlers manager with " + totalThreads + " threads.");
        ExecutorService executor = Executors.newFixedThreadPool(totalThreads);
        List<Future<?>> futures = new ArrayList<>();

        for (int i = 0; i < totalThreads; i++) {
            futures.add(executor.submit(new BatchHandler()));
        }

        for (Future<?> future : futures) {
            try {
                future.get();
            } catch (InterruptedException | ExecutionException e) {
                logger.error("Thread execution failed", e);
            }
        }

        executor.shutdown();
        logger.info("All threads finished.");
    }
}

