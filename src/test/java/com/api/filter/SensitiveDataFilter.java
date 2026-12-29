package com.api.filter;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class SensitiveDataFilter implements Filter {
private static final Logger LOGGER=LogManager.getLogger(SensitiveDataFilter.class);
	@Override
	public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec,
			FilterContext ctx) {
		LOGGER.info("****************REQUEST DETAILS*************");
		LOGGER.info("BASE URI : {} ",requestSpec.getURI());
		LOGGER.info("HTTP Method : {} ",requestSpec.getMethod());
		
		redactHeaders(requestSpec);
		redactRequestPayload(requestSpec);
		Response response = ctx.next(requestSpec, responseSpec);
		LOGGER.info("****************RESPONSE DETAILS*************");
		LOGGER.info("STATUS :{} ",response.getStatusLine());
		LOGGER.info("Response Time ms :{} ",response.timeIn(TimeUnit.MILLISECONDS));
		LOGGER.info("Response Headers : \n {} ",response.getHeaders());
		redacResponsePayload(response);
		return response;
	}
	 private void redactHeaders(FilterableRequestSpecification requestSpec) {
		List<Header> headers = requestSpec.getHeaders().asList();
		
		for (Header header : headers) {
			if(header.getName().equalsIgnoreCase("Authorization")) {
			
				LOGGER.info("Header {} : {} ",header.getName(),"\"[Redacted]\"");
		}
		else {
			LOGGER.info("Header {} : {} ",header.getName(),header.getValue());
		}
		}
		
	}
	 private void redacResponsePayload(Response response) {
		 String redacResponsePayload=response.asPrettyString();
			redacResponsePayload=redacResponsePayload.replaceAll("\"token\"\s*:\s*\"[^\"]+\"", "\"token\":\"[REDACTED]\"");
			
			LOGGER.info("Response Body \n {}",redacResponsePayload);
			
		
	}
	 public void redactRequestPayload(FilterableRequestSpecification requestSpec) {
		 if(requestSpec.getBody()!=null) {
			 //Only for Post Put Delete Payload ----> Body
			String requestPayload=requestSpec.getBody().toString();
			requestPayload=	requestPayload.replaceAll("\"password\"\s*:\s*\"[^\"]+\"", "\"password\":\"[REDACTED]\"");
			
			LOGGER.info("Request Body \n {}",requestPayload);
		 }
	 }

}
