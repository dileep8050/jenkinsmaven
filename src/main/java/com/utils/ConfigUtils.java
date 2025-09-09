package com.utils;

import io.opentelemetry.api.internal.ConfigUtil;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigUtils {
    private static final Properties prop = new Properties();
    static {
        try (InputStream input = ConfigUtil.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input != null) {
                prop.load(input);
            } else {
                throw new RuntimeException("config.properties not found in classpath!");
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }
    public static String get(String key) {
        String systemValue = System.getProperty(key);
        return (systemValue != null) ? systemValue : prop.getProperty(key);
    }
//    private static Properties prop;
//
//    static {
//        try {
//            FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/config.properties");
//            prop = new Properties();
//            prop.load(fis);
//        } catch (IOException e) {
//            throw new RuntimeException(e.getMessage());
//        }
//    }
//
//    public static String getProperty(String key) {
//        String systemValue = System.getProperty(key);
//        return (systemValue != null) ? systemValue : prop.getProperty(key);
//    }
}

