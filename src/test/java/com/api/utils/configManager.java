package com.api.utils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class configManager {
	private static Properties p=new Properties();
	private static  String path="config/config.properties";
	private static String env;
	private static final Logger LOGGER=LogManager.getLogger(configManager.class);
	private configManager() {
		
	}
	static {
		LOGGER.info("Reading value from the terminal ");
		if(System.getProperty("env")==null) {
			LOGGER.warn("Env  value is not set ... using qa as a default value ");
		}
		
		env=System.getProperty("env","qa");
		LOGGER.info("Running the tests in the env {}",env );
		env=env.toLowerCase().trim();
		switch(env) {
		case "dev" -> path="config/configdev.properties";
		
		case "qa" -> path="config/configqa.properties";
			
		case "uat" -> path="config/configuat.properties";
			
		default -> path="config/config.properties";
		}
		LOGGER.info("Usage of the properties file path{}",path);
		//pointing to config file
		InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
		if(input==null)
			throw new RuntimeException("there is no file " + path);
		try {
			//reading the config file
			
			//load the properties file with load()
			p.load(input);
		} catch (FileNotFoundException e) {
			LOGGER.error("Cannot find the file in the path{} ",path,e.getMessage());
			e.printStackTrace();
		}
		
		catch (IOException e) {
			LOGGER.error("something went wrong ",path,e.getMessage());
		  e.printStackTrace();
		}
	}
	public static String getProperty(String key) {
		
	 return p.getProperty(key);
		
	}

}
