package com.api.utils;

import static com.api.constant.Role.ENG;
import static com.api.constant.Role.FD;
import static com.api.constant.Role.QC;
import static com.api.constant.Role.SUP;
import static com.api.utils.configManager.getProperty;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.ANY;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.equalTo;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.constant.Role;
import com.api.request.model.UserCredentails;

public class AuthTokenGenerator {
	
	private static Map<Role, String> tokenCache=new ConcurrentHashMap<Role, String>();
	private static final Logger LOGGER=LogManager.getLogger(AuthTokenGenerator.class);

	private AuthTokenGenerator() {
		
	}
	public static String getToken(Role role) {
		LOGGER.info("Checking if the token for {} is present in the cache " , role );
		if(tokenCache.containsKey(role)) {
			LOGGER.info("token found for {}",role);
			return tokenCache.get(role);
		}
		LOGGER.info("token not found for the Login request for the role {},role");
		UserCredentails user=null;
		if(role==FD) {
			user=new UserCredentails("iamfd","password");
		}
		else if(role==SUP) {
			user=new UserCredentails("iamsup", "password");
		}
      else if(role==ENG) {
    	  user=new UserCredentails("iameng", "password");
		}
    else if(role==QC) {
    	user=new UserCredentails("iamqc", "password");
     }
		String token=given()
		  .baseUri(getProperty("BASE_URI"))
		  .contentType(JSON)
		  .and()
		  .accept(ANY)
		  .body(user)
		.when()
		 .post("login")
		.then()
		 .log().ifValidationFails()
		 .statusCode(200)
		 .body("message", equalTo("Success"))
		 .extract()
		 .body()
		 .jsonPath()
		 .getString("data.token");
		
		System.out.println("------------------------");
		LOGGER.info("Token cache for the future request");
		tokenCache.put(role, token);
		return token;
	}

}
