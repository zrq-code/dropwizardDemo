package com.rick.service;

import com.rick.DropwizardDemoConfiguration;


public class GreetingServiceImpl implements GreetingService{

    private final String message;


    public GreetingServiceImpl(DropwizardDemoConfiguration configuration) {
        this.message = configuration.getMessage();
    }

    @Override
    public String getGreeting() {
        return message;
    }
}
