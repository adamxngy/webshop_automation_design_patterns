package com.na.automation.core.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputFilter;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ConfigurationReader {
    private static final Logger logger = LogManager.getLogger(ConfigurationReader.class);
    private static final ConfigurationReader INSTANCE = new ConfigurationReader();

    private final Properties properties = new Properties();

    private ConfigurationReader() {
        String environment = System.getProperty("environment", "qa");
        String fileName = environment + ".properties";

        logger.info("Loading configuration files: {}", fileName);
        try (InputStream input = ConfigurationReader.class.getClassLoader().getResourceAsStream(fileName)) {
            if (input == null) {
                throw new IllegalArgumentException("Configuration file not found: " + fileName);
            }

            properties.load(input);
            logger.debug("Configuration loaded successfully");
        } catch (IOException e) {
            throw new IllegalStateException("Falied to load configuration:" + fileName, e);
        }
    }
    public static ConfigurationReader getInstance() {
        return INSTANCE;
    }
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new IllegalArgumentException("Property not found: "+key);
        }
        return value;
    }

}
