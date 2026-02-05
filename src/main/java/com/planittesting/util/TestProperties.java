package com.planittesting.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import com.planittesting.recovery.TestException;

public class TestProperties {

    private static final String DEFAULT_ENV = "st";
    private static final String ENV_PROPERTY = "test.env";
    private static final Properties properties = new Properties();

    static {
        String env = System.getProperty(ENV_PROPERTY, DEFAULT_ENV);
        String fileName = "application-" + env + ".properties";
        try (InputStream input = TestProperties.class.getClassLoader().getResourceAsStream(fileName)) {
            if (input != null) {
                properties.load(input);
            } else {
                throw new TestException("Properties file not found: " + fileName);
            }
        } catch (IOException e) {
            throw new TestException("Failed to load properties file: " + fileName, e);
        }
    }

    public static String get(String key) {
        if ("browser".equalsIgnoreCase(key)) {
            String sysBrowser = System.getProperty("browser");
            if (sysBrowser != null && !sysBrowser.isEmpty()) {
                return sysBrowser;
            }
        }
        String value = properties.getProperty(key);
        if (value == null) {
            throw new TestException("Property '" + key + "' not defined in environment properties file.");
        }
        return value;
    }
}
