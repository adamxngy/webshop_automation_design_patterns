package com.na.automation.business.service;

import com.na.automation.business.model.ComputerConfiguration;
import com.na.automation.core.config.ConfigurationReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ComputerDataService {
    private static final Logger logger = LogManager.getLogger(ComputerDataService.class);
    public static ComputerConfiguration getComputerConfiguration() {
        logger.debug("Preparing computer configuration test data");
        ConfigurationReader config = ConfigurationReader.getInstance();
        return new ComputerConfiguration(
                config.getProperty("computer.name"),
                config.getProperty("computer.processor"),
                config.getProperty("computer.ram"),
                Boolean.parseBoolean(config.getProperty("computer.hdd400")),
                Boolean.parseBoolean(config.getProperty("computer.windows10")),
                Boolean.parseBoolean(config.getProperty("computer.all.software"))
        );
    }
}
