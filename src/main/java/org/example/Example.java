package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Example {

    private static final Logger LOG_1 = LoggerFactory.getLogger(Example.class);
    private static final Logger LOG_2 = LoggerFactory.getLogger("org.example.Example");
    private static final Logger LOG = LoggerFactory.getLogger(Example.class);

    public static void main(String[] args) {
        LOG_1.info("Information from LOG_1");
        LOG_2.warn("Warning from LOG_2");

        LOG_1.info("Are the loggers the same? {}", LOG_1 == LOG_2);

        LOG.info("My name is {}. {} {}.", "Bond", "James", "Bond");
    }
}
