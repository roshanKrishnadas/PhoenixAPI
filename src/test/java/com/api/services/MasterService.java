package com.api.services;

import static com.api.utils.SpecUtil.requestSpec;
import static com.api.utils.SpecUtil.requestWithAuth;
import static io.restassured.RestAssured.given;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.constant.Role;
import com.api.request.model.UserCredentails;

import io.restassured.response.Response;

public class MasterService {
	
	private static final String MASTER_ENDPOINT="/master";
	private static final Logger LOGGER=LogManager.getLogger(MasterService.class);
	public Response master(Role role) {
		LOGGER.info("making  request for the payload {} with role {} ",MASTER_ENDPOINT,role);
	Response response=	given()
		.spec(requestWithAuth(role))
	   .when()
	    .post(MASTER_ENDPOINT);
	    
	    return response;
	}
	public Response masterWithNoAuth() {
		Response response=	given()
				.spec(requestSpec())
		   .when()
		    .post(MASTER_ENDPOINT);
		    
		    return response;
		}

}
