package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.database.DataBaseManager;
import com.database.models.CustomerProblemsDBModel;

public class CustomerProblemsDao {
	private static final Logger LOGGER=LogManager.getLogger(CustomerProblemsDao.class);
	private static final String PROBLEMS_DETAILS="""
			select * from map_job_problem where tr_job_head_id=?;
			""";
	
	private CustomerProblemsDao() {
		
	}
	public static CustomerProblemsDBModel getCustomerProblem(int tr_job_head_id) {
		CustomerProblemsDBModel problems = null;
		try {
			LOGGER.info("Getting the Database connection from the Database Manager");
			Connection con = DataBaseManager.getConnection();
			LOGGER.info("Executing the SQL  Query{} ",PROBLEMS_DETAILS);
			PreparedStatement statement = con.prepareStatement(PROBLEMS_DETAILS);
			statement.setInt(1, tr_job_head_id);
			ResultSet result = statement.executeQuery();
			while(result.next()) {
				problems=new CustomerProblemsDBModel(result.getInt("id"), result.getInt("tr_job_head_id"), result.getInt("mst_problem_id"), result.getString("remark"));
			}
		} catch (SQLException e) {
			LOGGER.error("Cannot convert result set to CustomerProblemsDBModel",e);
		}
		return problems;
	}

}
