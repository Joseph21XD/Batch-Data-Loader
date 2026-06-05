package com.enigma.orquestrator;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.apache.log4j.Logger;

import com.enigma.data.Factura;

public class Pipeline {
    private static final Logger logger = Logger.getLogger(Pipeline.class.getName());
    private final List<Predicate<Factura>> steps = new ArrayList<>();

    public Pipeline addStep(Predicate<Factura> step) {
        steps.add(step);
        return this;
    }

    public boolean execute(Factura input) {
        for (Predicate<Factura> step : steps) {
            boolean result = step.test(input);
            if (!result) {
                logger.info("Pipeline detenido por fallo en un paso.");
                return false;
            }
        }
        return true;
    }

}
