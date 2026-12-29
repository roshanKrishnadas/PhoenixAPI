package com.APITest;

import static com.api.utils.SpecUtil.responseSpec_OK;
import static com.api.utils.SpecUtil.responseSpec_textHTML;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasKey;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.services.MasterService;
@Listeners(com.listener.APITestListener.class)
public class MasterFDAPITest {
	private MasterService masterservice;
	
	@BeforeMethod(description ="initailizing the masterservice")
	public void setup() {
		masterservice=new MasterService();
	}
	@Test(description="verifying the MAsterAPI is giving correct Response",groups= {"api","regression","smoke"})
	public void createJobFd() {
		masterservice.master(Role.FD)
	   .then()
	    .spec(responseSpec_OK())
	    .body("message", equalTo("Success"))
	    .body("data", notNullValue())
		.body("data",hasKey("mst_oem"))
		.body("data",hasKey("mst_model"))
		.body("$",hasKey("message"))
		.body("$",hasKey("data"))
		.body("data.mst_oem.size()", equalTo(2))
		.body("data.mst_model.size()", greaterThan(0))
		.body("data.mst_oem.id", everyItem(notNullValue()))
		.body("data.mst_model.name", everyItem(notNullValue()))
		.body(matchesJsonSchemaInClasspath("Response_Schema/MasterFD.json"));
	   
		
	}
	@Test(description="verifying the MasterAPI  is giving 401 status code for invalid token",groups= {"api","negative","regression","smoke"})
	public void createJob_MissingHeaders() {
		masterservice.masterWithNoAuth()
	   .then()
	    .spec(responseSpec_textHTML(401));
	}

}
