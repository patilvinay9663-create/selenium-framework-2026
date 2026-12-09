package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

	public static Properties loadProperties() {

	    Properties properties = new Properties();

	    try (InputStream file = ConfigReader.class.getClassLoader()
	            .getResourceAsStream("config.properties")) {

	        if (file == null) {
	            throw new RuntimeException("config.properties file not found");
	        }

	        properties.load(file);

	    } catch (IOException e) {
	        throw new RuntimeException("Unable to load configuration file", e);
	    }

	    return properties;
	}
	
	public static void validateProperties(Properties properties) {

	    String[] requiredKeys = {
	        "url",
	        "browser",
	        "username",
	        "password",
	        "timeout"
	    };

	    for (String key : requiredKeys) {

	        if (properties.getProperty(key) == null ||
	                properties.getProperty(key).trim().isEmpty()) {

	            throw new RuntimeException(
	                "Missing or empty configuration: " + key
	            );
	        }
	    }
	}
    

}