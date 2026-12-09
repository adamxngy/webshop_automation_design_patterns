package com.na.automation.business.service;

import com.na.automation.business.model.ComputerConfiguration;
import com.na.automation.business.pages.ConfigureComputerPage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggingComputerServiceDecorator implements ComputerService {
    private static final Logger logger = LogManager.getLogger(LoggingComputerServiceDecorator.class);
    private final ComputerService delegate;
    public LoggingComputerServiceDecorator(ComputerService delegate) {
        this.delegate = delegate;
    }

    @Override
    public void configureComputer(ConfigureComputerPage computerPage, ComputerConfiguration configuration) {
        logger.info("Configuring computer: {}", configuration.getProductName());
        delegate.configureComputer(computerPage, configuration);
        logger.info("Computer configuration completed");
    }
}
