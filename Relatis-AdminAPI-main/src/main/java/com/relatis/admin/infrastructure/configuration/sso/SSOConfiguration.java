package com.relatis.admin.infrastructure.configuration.sso;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("sso.url")
public class SSOConfiguration {
    private String baseUrl;

    private String tokenValidation;

    private String whitelistUrls;

    private String login;

    private String createOrUpdate;

	public String getBaseUrl() {
		return baseUrl;
	}

	public void setBaseUrl(String baseUrl) {
		this.baseUrl = baseUrl;
	}

	public String getTokenValidation() {
		return tokenValidation;
	}

	public void setTokenValidation(String tokenValidation) {
		this.tokenValidation = tokenValidation;
	}

	public String getWhitelistUrls() {
		return whitelistUrls;
	}

	public void setWhitelistUrls(String whitelistUrls) {
		this.whitelistUrls = whitelistUrls;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getCreateOrUpdate() {
		return createOrUpdate;
	}

	public void setCreateOrUpdate(String createOrUpdate) {
		this.createOrUpdate = createOrUpdate;
	}
    
    
}
