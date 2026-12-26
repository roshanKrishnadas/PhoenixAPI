package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.database.DataBaseManager;
import com.database.models.CustomerProductDBModel;

public class CustomerProductDao {
	private static final Logger LOGGER=LogManager.getLogger(CustomerProductDao.class);
	private static String CUSTOMER_PRODUCT_QUERIES="""
			Select * from tr_customer_product    where id=?;
			""";
	
	public static CustomerProductDBModel getCustomerProductInfo(int customerID) {
		CustomerProductDBModel customer = null;
	   try {
		   LOGGER.info("Getting the Database connection from the Database Manager");
		Connection con = DataBaseManager.getConnection();
		LOGGER.info("Executing the SQL  Query{} ",CUSTOMER_PRODUCT_QUERIES);
		   PreparedStatement statement = con.prepareStatement(CUSTOMER_PRODUCT_QUERIES);
		   statement.setInt(1, customerID);
		   ResultSet result = statement.executeQuery();
		   while (result.next()) {
			   System.out.println(result.getString("imei1"));
			customer=new CustomerProductDBModel(result.getInt("id"), result.getInt("mst_model_id"),result.getString("dop"), result.getString("popurl"), result.getString("imei2"), result.getString("imei1"), result.getString("serial_number"));
		}
	} catch (SQLException e) {
		LOGGER.error("Cannot convert result set to CustomerProductDBModel",e);
	}
		return customer;
	}
	

}
