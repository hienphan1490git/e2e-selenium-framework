package config;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties;
    static {
        try {
            properties = new Properties();
            properties.load( ConfigReader.class.getClassLoader().getResourceAsStream("qaConfig.properties"));
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String get (String key) {
        return properties.getProperty(key);
    }

    public static int getRetryCount() {
        return Integer.parseInt(properties.getProperty("retry.count"));
    }
}
