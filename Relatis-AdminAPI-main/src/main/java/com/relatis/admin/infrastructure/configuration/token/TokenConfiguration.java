package com.relatis.admin.infrastructure.configuration.token;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("token.config")
public class TokenConfiguration {
	
    private Integer keyExpiryTimeMins;

    private String identifier;

    private Integer tokenExpiryTimeMins;

	public Integer getKeyExpiryTimeMins() {
		return keyExpiryTimeMins;
	}

	public void setKeyExpiryTimeMins(Integer keyExpiryTimeMins) {
		this.keyExpiryTimeMins = keyExpiryTimeMins;
	}

	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}

	public Integer getTokenExpiryTimeMins() {
		return tokenExpiryTimeMins;
	}

	public void setTokenExpiryTimeMins(Integer tokenExpiryTimeMins) {
		this.tokenExpiryTimeMins = tokenExpiryTimeMins;
	}
    
    
}
