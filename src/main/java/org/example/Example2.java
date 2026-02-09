package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Example2 {
    private static final Logger LOG = LoggerFactory.getLogger(Example2.class);

    public static void main(String[] args) {
        int number = 1;
        int divisor = 0;

        try {
            int result = number / divisor;
        } catch (ArithmeticException e) {
            LOG.error("Something went wrong with divisor {}", divisor, e);
            LOG.error("{} Something went wrong with divisor {}", e, divisor);
        }
    }
}
