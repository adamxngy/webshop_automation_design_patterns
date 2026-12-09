package com.na.automation.business.service;

import com.na.automation.business.model.ComputerConfiguration;
import com.na.automation.business.pages.ConfigureComputerPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public interface ComputerService {
    void configureComputer(ConfigureComputerPage computerPage, ComputerConfiguration configuration);
}
