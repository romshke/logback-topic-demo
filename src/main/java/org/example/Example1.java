package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Example1 {

    private static final Logger LOG = LoggerFactory.getLogger(Example1.class);

    public static void main(String[] args) {
        LOG.info("My name is {}. {} {}.", "Bond", "James", "Bond");
    }
}
