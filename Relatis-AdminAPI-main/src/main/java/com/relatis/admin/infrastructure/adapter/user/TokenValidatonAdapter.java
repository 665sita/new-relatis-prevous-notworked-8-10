package com.relatis.admin.infrastructure.adapter.user;

import java.sql.Timestamp;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import com.relatis.admin.domain.commonutils.RelatisUtility;
import com.relatis.admin.domain.customExceptions.InvalidSSOTokenException;
import com.relatis.admin.infrastructure.configuration.sso.SSOConfiguration;
import com.relatis.admin.infrastructure.configuration.token.TokenConfiguration;
import com.relatis.admin.infrastructure.database.entity.TokenDetails;
import com.relatis.admin.infrastructure.database.repository.TokenDetailRepository;
import com.relatis.admin.infrastructure.security.sso.SSOInteractor;
import com.relatis.admin.infrastructure.util.EncryptionUtil;
import com.relatis.admin.infrastructure.util.TokenUtil;

@Component
public class TokenValidatonAdapter implements HandlerInterceptor {
    private static final Logger logger = LoggerFactory.getLogger(TokenValidatonAdapter.class);

    private static final String TOKEN_NAME = "authtoken";
    private static final String COMMA_SEPERATOR = ",";
    private SSOInteractor ssoInteractor;
    private SSOConfiguration ssoConfiguration;
    private TokenDetailRepository tokenDetailRepository;
    private TokenConfiguration tokenConfiguration;

    public TokenValidatonAdapter(SSOInteractor ssoInteractor, SSOConfiguration ssoConfiguration, TokenDetailRepository tokenDetailRepository, TokenConfiguration tokenConfiguration) {
        this.ssoInteractor = ssoInteractor;
        this.ssoConfiguration = ssoConfiguration;
        this.tokenDetailRepository = tokenDetailRepository;
        this.tokenConfiguration = tokenConfiguration;
    }
    
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!IsSSOValidationRequired(request.getRequestURI())) {
            final String params = "{\"token\":\"" + request.getHeader(TOKEN_NAME) + "\"}";
            String isTokenValid = String.valueOf(ssoInteractor.execute(params, getTokenValidationURL()));
            if (isTokenValid.equalsIgnoreCase("FALSE")) {
                throw new InvalidSSOTokenException("INVALID SSO TOKEN");
            }
        }

        return false;
    }

    private Boolean IsSSOValidationRequired(String requestedUrl) {

        return convertStringToArrayByDelimeter(ssoConfiguration.getWhitelistUrls(), COMMA_SEPERATOR).stream().anyMatch(requestedUrl::contains);
    }

    private List<String> convertStringToArrayByDelimeter(String subscriptionFor, String delimeter) {
        if (!StringUtils.isEmpty(subscriptionFor)) {
            return Arrays.asList(subscriptionFor.split(delimeter, -1));
        }
        return Collections.emptyList();
    }

    public String getTokenValidationURL() {

        return new StringBuilder(ssoConfiguration.getBaseUrl()).append(ssoConfiguration.getTokenValidation()).toString();    //Construct url for sso token validation.
    }

    public void isTokenValid(String token) {
    	   	
		String decryptToken = EncryptionUtil.decryptwithKey(token, new TokenUtil().getSecondSecVal());
		System.out.println("decryptToken "+decryptToken);
		Date date = new Date();
		ZonedDateTime zdt = RelatisUtility.getZonedDateTime(date);
		TokenDetails tokenDetails = tokenDetailRepository.validateToken(decryptToken,Timestamp.valueOf(zdt.toLocalDateTime()));
        
        if (null == tokenDetails) {
            throw new InvalidSSOTokenException("INVALID SSO TOKEN");
        } else {
        	zdt = zdt.plusMinutes(Integer.valueOf(tokenConfiguration.getTokenExpiryTimeMins()));
        	tokenDetails.setToken(decryptToken);
        	tokenDetails.setExpiryDateTime(Timestamp.valueOf(zdt.toLocalDateTime()));
    		tokenDetailRepository.save(tokenDetails);	
        }
        
    }
}
