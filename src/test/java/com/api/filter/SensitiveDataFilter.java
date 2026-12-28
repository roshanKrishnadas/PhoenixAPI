package com.api.filter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class SensitiveDataFilter implements Filter {
private static final Logger LOGGER=LogManager.getLogger(SensitiveDataFilter.class);
	@Override
	public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec,
			FilterContext ctx) {
		System.out.println("------------------Hello from the filter--------------");
		redactPayload(requestSpec);
		Response response = ctx.next(requestSpec, responseSpec);
		System.out.println("------------------I got the response in filter--------------");
		redacResponsePayload(response);
		return response;
	}
	 private void redacResponsePayload(Response response) {
		 String redacResponsePayload=response.asPrettyString();
			redacResponsePayload=redacResponsePayload.replaceAll("\"token\"\s*:\s*\"[^\"]+\"", "\"token\":\"[REDACTED]\"");
			
			LOGGER.info("Response Body{}",redacResponsePayload);
			
		
	}
	 public void redactPayload(FilterableRequestSpecification requestSpec) {
			String requestPayload=requestSpec.getBody().toString();
			requestPayload=	requestPayload.replaceAll("\"password\"\s*:\s*\"[^\"]+\"", "\"password\":\"[REDACTED]\"");
			
			LOGGER.info("Request Body{}",requestPayload);
		 
	 }

}
