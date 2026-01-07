package com.shopping.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfiguration
{
	Properties prop;
	String path="C:\\Users\\DELL\\Desktop\\Demo\\shopping\\configuration\\config.properties";

    // Constructor
    public ReadConfiguration() {
        try {
            FileInputStream fis = new FileInputStream(path);
            prop = new Properties();
            prop.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read URL
    public String getApplicationURL() {
        return prop.getProperty("url");
    }

    // Read Browser
    public String getBrowser() {
        return prop.getProperty("browser");
    }

}
