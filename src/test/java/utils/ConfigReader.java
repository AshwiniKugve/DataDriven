package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    static {
        try {
            prop = new Properties();
            InputStream input = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            prop.load(input);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties");
        }
    }

    // Get base URL //getter method
    public static String getBaseUrl() {
        return prop.getProperty("baseUrl");
    }

    // Get browser
    public static String getBrowser() {
        return prop.getProperty("browser");
    }
}