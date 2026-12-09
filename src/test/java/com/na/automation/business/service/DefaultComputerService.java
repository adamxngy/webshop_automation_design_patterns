package com.na.automation.business.service;

import com.na.automation.business.model.ComputerConfiguration;
import com.na.automation.business.pages.ConfigureComputerPage;

public class DefaultComputerService implements ComputerService {
    @Override
    public void configureComputer (ConfigureComputerPage computerPage, ComputerConfiguration configuration) {
        computerPage.selectProcessor((configuration.getProcessor()));
        computerPage.selectRam((configuration.getRam()));
        if(configuration.isHdd400()) {
            computerPage.selectHdd400();
        }

        if (configuration.isWindows10()) {
            computerPage.selectWindows10();
        }

        if(configuration.isAllSoftware()) {
            computerPage.selectSoftware();
        }
    }
}
