package com.rick.service;

import com.sun.tools.javac.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class test {
    private static final Logger log = LoggerFactory.getLogger(test.class);

    public static void main(String[] args) {
        log.info("Should be GREEN");
        log.warn("Should be YELLOW");
        log.error("Should be RED");
    }
}
