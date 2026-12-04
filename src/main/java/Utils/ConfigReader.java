package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final String CONFIG_PATH = "src/test/resources/Config.properties";
    private static final String TESTDATA_PATH = "src/test/resources/TestData/booking.properties";

    private static final Properties config = load(CONFIG_PATH);
    private static final Properties testData = load(TESTDATA_PATH);

    private static Properties load(String path) {
        Properties props = new Properties();
        try
        {
            FileInputStream fis = new FileInputStream(path);
            props.load(fis);
        }
        catch (IOException e)
        {
            System.out.println("Error loading properties file");
        }
        return props;
    }

    public static String get(String key) {
        return config.getProperty(key);
    }

    public static String data(String key) {
        return testData.getProperty(key);
    }

    public static String getPassword(String key) {
        return config.getProperty(key);
    }

}
