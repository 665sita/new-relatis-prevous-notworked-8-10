package com.relatis.admin;

import com.amazonaws.serverless.exceptions.ContainerInitializationException;
import com.amazonaws.serverless.proxy.model.AwsProxyRequest;
import com.amazonaws.serverless.proxy.model.AwsProxyResponse;
import com.amazonaws.serverless.proxy.spring.SpringBootLambdaContainerHandler;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

public class LambdaHandler implements RequestHandler<AwsProxyRequest, AwsProxyResponse> {


		private static final SpringBootLambdaContainerHandler<AwsProxyRequest, AwsProxyResponse> handler;

	    static {
	        try {
	            handler = SpringBootLambdaContainerHandler.getAwsProxyHandler(RELATISAdminApplication.class);
	        } catch (ContainerInitializationException e) {
	            throw new RuntimeException("Could not initialize Spring Boot application", e);
	        }
	    }	

		@Override
		public AwsProxyResponse handleRequest(AwsProxyRequest input, Context context) {
			// TODO Auto-generated method stub
			return null;
		}
}
