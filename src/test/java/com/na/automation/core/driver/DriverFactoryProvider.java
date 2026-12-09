package com.na.automation.core.driver;

import java.util.Locale;

public final class DriverFactoryProvider {
    private DriverFactoryProvider() {
    }

    public static DriverFactory getFactory(String browser) {
        return switch (browser.toLowerCase(Locale.ROOT)) {
            case "chrome" -> new ChromeDriverFactory();
            case "firefox" -> new FirefoxDriverFactory();
            case "edge" -> new EdgeDriverFactory();
            default -> throw new IllegalArgumentException(
                    "Unsupported browser: " + browser);
        };
    }
}
