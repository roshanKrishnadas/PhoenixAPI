package com.dataproviders;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;

import com.api.request.model.CreateJobFD;
import com.api.utils.CSVReaderUtil;
import com.api.utils.CreateJobMapper;
import com.api.utils.ExcelReaderUtils;
import com.api.utils.FakerDataGenerator;
import com.api.utils.JSONReaderUtil;
import com.database.dao.CreateJobPayloadDataDao;
import com.dataproviders.api.bean.CreateJobBean;
import com.dataproviders.api.bean.UserBEAN;

public class DataProvidersUtils {
	private static final Logger LOGGER=LogManager.getLogger(DataProvidersUtils.class);
	@DataProvider(name = "LoginAPIDataProvider",parallel = true)
public static Iterator<UserBEAN> loginAPIDataProvider() {
		LOGGER.info("Loading data from CSV file testData/LoginCreds.csv ");
		return CSVReaderUtil.loadCSVFile("testData/LoginCreds.csv",UserBEAN.class);
		
	
}
	@DataProvider(name="CreateJobAPIDataProvider",parallel=true)
	public static Iterator<CreateJobFD> createJobAPIDataProvider() {
		LOGGER.info("Loading data from CSV file testData/CreateJobData.csv");
		Iterator<CreateJobBean> create = CSVReaderUtil.loadCSVFile("testData/CreateJobData.csv",CreateJobBean.class );
		List<CreateJobFD> createFDPayloadList=new ArrayList<CreateJobFD>();
		while(create.hasNext()) {
			CreateJobBean temBean = create.next();
			CreateJobFD tempPayload = CreateJobMapper.mapper(temBean);
			createFDPayloadList.add(tempPayload);
			
		}
		return createFDPayloadList.iterator();
	}
	
	@DataProvider(name="CreateJobAPIFakeDataProvider",parallel=true)
	public static Iterator<CreateJobFD> createJobAPIFakeDataProvider() {
		
		String fakercount=System.getProperty("fakercount", "5");
		int fakercountInt = Integer.parseInt(fakercount);
		LOGGER.info("Generating the fake Data and the count is {}",fakercountInt);
		
		Iterator<CreateJobFD> createJobPayload = FakerDataGenerator.generateFakerCreateJobData(fakercountInt);
		return createJobPayload;
		}
	@DataProvider(name = "LoginAPIJSONDataProvider",parallel = true)
	public static Iterator<UserBEAN> loginAPIJSONDataProvider() {
		LOGGER.info("Loading data from JSON file testData/LoginAPI.json");
			return JSONReaderUtil.loadJSON("testData/LoginAPI.json",UserBEAN[].class);
			
	}
	
	@DataProvider(name = "CreateJobAPIJSONDataProvider",parallel = true)
	public static Iterator<CreateJobFD> CreateJobAPIJSONDataProvider() {
		LOGGER.info("Loading data from JSON file testData/CreateJob.json");
			return JSONReaderUtil.loadJSON("testData/CreateJob.json",CreateJobFD[].class);
			
	}
	@DataProvider(name = "LoginAPIExcelDataProvider",parallel = true)
	public static Iterator<UserBEAN> LoginAPIExcelDataProvider() {
		LOGGER.info("Loading data from Excel file testData/Pheonixtestdata.xlsx");
			return ExcelReaderUtils.loadExcelFile("testData/Pheonixtestdata.xlsx","LoginTestData", UserBEAN.class);
			
	}
	@DataProvider(name="CreateJobAPIExcelDataProvider",parallel=true)
	public static Iterator<CreateJobFD> createJobAPIExcelDataProvider() {
		LOGGER.info("Loading data from Excel file testData/Pheonixtestdata.xlsx");
		Iterator<CreateJobBean> create = ExcelReaderUtils.loadExcelFile("testData/Pheonixtestdata.xlsx", "CreateJobTestData", CreateJobBean.class);
		List<CreateJobFD> createFDPayloadList=new ArrayList<CreateJobFD>();
		while(create.hasNext()) {
			CreateJobBean temBean = create.next();
			CreateJobFD tempPayload = CreateJobMapper.mapper(temBean);
			createFDPayloadList.add(tempPayload);
			
		}
		return createFDPayloadList.iterator();
	}
	
	
	@DataProvider(name="CreateJobAPIDBDataProvider",parallel=true)
	public static Iterator<CreateJobFD> CreateJobAPIDBDataProvider() {
		LOGGER.info("Loading data from DB file CreateJobPayloadDataDao");
		List<CreateJobBean> beanList = CreateJobPayloadDataDao.getCreateJobPayloadData();
		List<CreateJobFD> payloadList=new ArrayList<CreateJobFD>();
		
		for (CreateJobBean bean : beanList) {
			CreateJobFD payload = CreateJobMapper.mapper(bean);
			payloadList.add(payload);
			
			
		}
		return payloadList.iterator();
	}
}
