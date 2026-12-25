package com.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JSONReaderUtil {
	private static final Logger LOGGER=LogManager.getLogger(JSONReaderUtil.class);
	public static <T> Iterator<T> loadJSON(String filename,Class<T[]> classes)  {
		LOGGER.info("Reading the json from the file{}",filename);
	InputStream ip = Thread.currentThread().getContextClassLoader().getResourceAsStream(filename);

	          
	    ObjectMapper mapper =new ObjectMapper();
	       T[] classArray;
	       List<T> list = null;
		try {
			classArray = mapper.readValue(ip, classes);
			list = Arrays.asList(classArray);
		} catch (IOException e) {
			LOGGER.error("cannot read the json from file {}",filename,e);
			e.printStackTrace();
		}
		return list.iterator() ;      
	                 
	    
	             
	              
	             
	}         
}
