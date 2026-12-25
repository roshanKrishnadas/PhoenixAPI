package com.api.services;

import static com.api.utils.SpecUtil.requestSpec;
import static io.restassured.RestAssured.given;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.request.model.UserCredentails;

import io.restassured.response.Response;

public class AuthServices {
	private static final String LOGIN_ENDPOINT="/login";
	private static final Logger LOGGER=LogManager.getLogger(AuthServices.class);
	public  Response login(Object user) {
		LOGGER.info("making logging request for the payload {} ",((UserCredentails)user).username());
		 Response response = given()
		     .spec(requestSpec(user))
		    .when()
		     .post(LOGIN_ENDPOINT);
  return response;
	}

}
