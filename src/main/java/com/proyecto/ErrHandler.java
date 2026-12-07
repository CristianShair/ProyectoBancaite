package com.proyecto;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import org.xml.sax.ErrorHandler;

public class ErrHandler{
    private static final Logger logger = Logger.getLogger(ErrorHandler.class.getName());

    public static void filter(Throwable t){
        logger.log(Level.SEVERE, t.getMessage());
        StringWriter sw = new StringWriter();
        t.printStackTrace(new PrintWriter(sw));
        String outcome = sw.toString().lines().filter(l -> l.startsWith("Cased by")||l.contains("com.proyecto")).collect(Collectors.joining("\n"));
        logger.severe(outcome);
    }
}