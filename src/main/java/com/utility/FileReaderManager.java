package com.utility;

import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class FileReaderManager {
    private static Properties properties;
    public static void setProperties(){
        if(properties == null) {
            try {
                //path configuration from project resources loading properties in file engine
                File file = new File("Src/main/resources/TestData.properties");
                FileInputStream fis = new FileInputStream(file);
                properties = new Properties();
                properties.load(fis);
            } catch (Exception e) {
                System.out.println("property setup initialization failed: " + e.getMessage());
            }
        }
        }
        public static String getProperty(String key) {
        setProperties();
        return properties.getProperty(key);
    }

}
