package com.enigma.orquestrator;

import java.util.concurrent.ArrayBlockingQueue;

import org.apache.log4j.Logger;

import com.enigma.data.Factura;

public class BillRepository {
    private static final Logger logger = Logger.getLogger(BillRepository.class.getName());
    private static ArrayBlockingQueue<Factura> batchQueue;
    private static int capacity;
    private static int totalthreads;

    public static void initialize(int repo_size, int total_threads) {
        capacity = repo_size;
        totalthreads = total_threads;
        batchQueue = new ArrayBlockingQueue<>(capacity);
    }

    public static Factura take() {
        Factura batch = null;
        try {
            batch = batchQueue.take();
        } catch (InterruptedException ex) {
            logger.error(null, ex);
        }
        return batch;
    }

    public static void put(Factura batchName) {
        try {
            batchQueue.put(batchName);
            logger.debug("Bill " + batchName + "Loaded to Repo");
        } catch (InterruptedException ex) {
            logger.error(null, ex);
        }
    }

    public static void stop() {
        try {
            for (int i = 0; i < totalthreads; i++) {
                batchQueue.put(new Factura("terminate"));
                logger.debug("Termination Loaded to Repo");
            }
        } catch (InterruptedException ex) {
            logger.error(null, ex);
        }
    }

    public static boolean isEmpty() {
        return batchQueue.isEmpty();
    }

    public static long getSize() {
        return batchQueue.size();
    }

    public static void clear() {
        batchQueue.clear();
    }

}
