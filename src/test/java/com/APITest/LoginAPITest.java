package com.APITest;

import static com.api.utils.SpecUtil.responseSpec_OK;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.services.AuthServices;
import com.dataproviders.api.bean.UserBEAN;

@Listeners(com.listener.APITestListener.class)
public class LoginAPITest {
	// private UserCredentails user;Success
	   private UserBEAN user;		
	 private AuthServices authService;
	
	@BeforeMethod
	public void setUp() {
      user=new UserBEAN("iamfd", "password");
      authService=new AuthServices();
	}
    @Test(description = "Verifying the loging API for FD user",groups = {"api","regression","smoke"})
	public void loginTest() throws IOException {
    	authService.login(user)
		 .then() 
		  .spec(responseSpec_OK())
		  .body("message",equalTo("Success"))
		  .body(matchesJsonSchemaInClasspath("Response_Schema/LoginResponse.json"));
		  
		   
	}
    
   
	
}
