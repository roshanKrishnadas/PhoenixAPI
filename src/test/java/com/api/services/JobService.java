package com.api.services;

import static com.api.utils.SpecUtil.requestWithAuth;
import static io.restassured.RestAssured.given;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.constant.Role;
import com.api.request.model.CreateJobFD;
import com.api.utils.SpecUtil;

import io.restassured.response.Response;

public class JobService {
	private static final String CREATE_JOB_ENDPOINT="/job/create";
	private static final String SEARCH_ENDPOINT="/job/search";
	private static final Logger LOGGER=LogManager.getLogger(JobService.class);
	
	public Response create(Role role,CreateJobFD createjobfd ) {
		LOGGER.info("Making request for {} with role{} and payload {}",CREATE_JOB_ENDPOINT,role,createjobfd);
	Response response = given()
		  .spec(requestWithAuth(role, createjobfd))
		 .when()
	  .post(CREATE_JOB_ENDPOINT);
	return response;
	}
	
	public Response search(Role role,Object payload ) {
		LOGGER.info("Making request for {} with role {} and payload {}",SEARCH_ENDPOINT,role,payload);
		Response response = given()
			               .spec(SpecUtil.requestWithAuth(role))
			               .body(payload)
			               .post(SEARCH_ENDPOINT);
			               
					  
		return response;
		}

}
