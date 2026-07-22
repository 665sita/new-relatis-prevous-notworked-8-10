package com.relatis.admin.infrastructure.security.sso;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.google.gson.Gson;
import com.relatis.admin.domain.customExceptions.InvalidInputException;
import com.relatis.admin.infrastructure.configuration.sso.SSOConfiguration;
/**
 * This class is responsible to establish communication between SSO and RELATISBaseAdmin application.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */

@Component
public class SSOInteractorImpl implements SSOInteractor {

    private static final Logger logger = LoggerFactory.getLogger(SSOInteractorImpl.class);

    SSOConfiguration ssoConfiguration;

    public SSOInteractorImpl(SSOConfiguration ssoConfiguration) {
        this.ssoConfiguration = ssoConfiguration;
    }

    @Override
    public Object execute(String data, String url) {
        try {
            var client = HttpClient.newHttpClient();
            
            var request = HttpRequest.newBuilder().uri(URI.create(url)).header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(data)).build();

            var response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() == 200) {
            	 System.out.println("Response>>>>>>>>>>>>"+new Gson().toJson(response));            
                 
                return response.body();
            } else {
                throw new InvalidInputException("Kindly re-check the input");
            }
        } catch (IOException | InterruptedException exception) {
        	exception.printStackTrace();
            throw new InvalidInputException(exception.getMessage());

        }
    }
}
