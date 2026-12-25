package com.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.poiji.bind.Poiji;

public class ExcelReaderUtils {
	private static final Logger LOGGER=LogManager.getLogger(ExcelReaderUtils.class);
private ExcelReaderUtils(){
	
}
	public static <T> Iterator<T> loadExcelFile(String xlxsFile,String sheetName,Class<T> clazz)  {
		LOGGER.info("Reading the test data from .xlsx file{} and the sheetname is{}",xlxsFile,sheetName);
		
		InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(xlxsFile);
		            XSSFWorkbook xssfWB=null;;
		            XSSFSheet mysheet=null;
					try {
						xssfWB = new XSSFWorkbook(is);
						
					} catch (IOException e) {
						LOGGER.error("cannot read the file{}",xlxsFile,e);
						e.printStackTrace();
					}
		            
					mysheet = xssfWB.getSheet(sheetName);
					LOGGER.info("converting the xlsxsheet{} to POJO class of type{}",sheetName,clazz);
					List<T> dataList = Poiji.fromExcel(mysheet, clazz);
					return dataList.iterator();
		            
	}

}
