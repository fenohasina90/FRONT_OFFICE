package main.java.com.util;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = null;
    
    static {
        try {
            properties = new Properties();
            
            // Essayer de charger depuis le classpath ou le répertoire de l'application
            InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("conf.properties");
            
            // Si pas trouvé dans le classpath, essayer le chemin direct
            if (input == null) {
                // Chemin pour Tomcat webapp
                String configPath = System.getProperty("catalina.base") != null 
                    ? System.getProperty("catalina.base") + "/webapps/FrontOffice/conf.properties"
                    : "conf.properties";
                input = new FileInputStream(configPath);
            }
            
            properties.load(input);
            input.close();
            
        } catch (Exception e) {
            System.err.println("Erreur lors du chargement de conf.properties: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static String getProperty(String key) {
        if (properties == null) {
            return null;
        }
        return properties.getProperty(key);
    }
    
    public static String getProperty(String key, String defaultValue) {
        if (properties == null) {
            return defaultValue;
        }
        return properties.getProperty(key, defaultValue);
    }
    
    public static String getApiToken() {
        return getProperty("api.token", "");
    }
    
    public static String getApiBaseUrl() {
        return getProperty("api.base.url", "http://localhost:8080/BackOffice");
    }
}
