package Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {

	private static Properties prop =new Properties();
	
	public ConfigManager(){
        try {
            FileInputStream fileInputStream = new FileInputStream("src/test/resources/conf/config.properties");
            prop.load(fileInputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	public static String getProperty(String key) {
		// TODO Auto-generated method stub
		return prop.getProperty(key);
	}

}