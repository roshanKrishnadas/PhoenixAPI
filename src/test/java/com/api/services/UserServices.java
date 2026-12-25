package com.api.services;

import static com.api.constant.Role.FD;
import static com.api.utils.SpecUtil.requestWithAuth;
import static io.restassured.RestAssured.given;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.constant.Role;

import io.restassured.response.Response;

public class UserServices {
	
	private static final String USER_ENDPOINT="/userdetails";
	private static final Logger LOGGER=LogManager.getLogger(UserServices.class);
	
	public Response user(Role role) {
		LOGGER.info("making request for {} with role {} ",USER_ENDPOINT,role);
		Response response = given()
		 .spec(requestWithAuth(role))
		.when()
		 .get(USER_ENDPOINT);
		return response;
	}

}
