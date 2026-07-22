package com.relatis.admin.infrastructure.adapter.user;

import java.sql.Timestamp;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.relatis.admin.domain.commonutils.RelatisUtility;
import com.relatis.admin.domain.customExceptions.FailedToGetApplicationUserException;
import com.relatis.admin.domain.customExceptions.FailedToValidateUserLogin;
import com.relatis.admin.domain.model.LoginDetails;
import com.relatis.admin.domain.port.outgoing.user.GetAppUserByEmailPort;
import com.relatis.admin.domain.port.outgoing.user.UpdateAppUserPort;
import com.relatis.admin.domain.port.outgoing.user.ValidateUserLoginPort;
import com.relatis.admin.infrastructure.configuration.sso.SSOConfiguration;
import com.relatis.admin.infrastructure.configuration.token.TokenConfiguration;
import com.relatis.admin.infrastructure.database.entity.AppUserEntity;
import com.relatis.admin.infrastructure.database.entity.TokenDetails;
import com.relatis.admin.infrastructure.database.repository.AppUserRepository;
import com.relatis.admin.infrastructure.database.repository.TokenDetailRepository;
import com.relatis.admin.infrastructure.security.sso.SSOInteractor;
import com.relatis.admin.infrastructure.util.EncryptionUtil;
import com.relatis.admin.infrastructure.util.TokenUtil;
/**
 * This class is responsible to test user login.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */

@Component
public class UserLoginValidationAdaptor implements ValidateUserLoginPort,GetAppUserByEmailPort, UpdateAppUserPort {
    private Logger logger = LoggerFactory.getLogger(UserLoginValidationAdaptor.class);
    private SSOInteractor ssoInteractor;
    private SSOConfiguration ssoConfiguration;
    private AppUserRepository appUserRepository;
    private TokenConfiguration tokenConfiguration;
    private TokenDetailRepository tokenDetailRepository;

    public UserLoginValidationAdaptor(AppUserRepository appUserRepository, SSOInteractor ssoInteractor, SSOConfiguration ssoConfiguration, TokenConfiguration tokenConfiguration, TokenDetailRepository tokenDetailRepository) {
    	this.appUserRepository = appUserRepository;
        this.ssoInteractor = ssoInteractor;
        this.ssoConfiguration = ssoConfiguration;
        this.tokenConfiguration = tokenConfiguration;
        this.tokenDetailRepository = tokenDetailRepository;
    }

    @Override
    public String isUserValid(LoginDetails loginDetails) {
       // logger.info("Going to pass user detail {} for SSO validation.",loginDetails);
        return String.valueOf(ssoInteractor.execute(objToJsonString(loginDetails), new StringBuilder(ssoConfiguration.getBaseUrl()).append(ssoConfiguration.getLogin()).toString()));
        //check if the user valid and return token
    }
    
    /*
    
    @Override
	public String isUserValidLocalAdept(LoginDetails loginDetails) {
		String errorMSG = null;
		try {
			List<AppUser> appUserList =ssoDAO.validateLogin(loginDetails);
			if(!appUserList.isEmpty()) {
				AppUser appUser = appUserList.get(0);
				
				List<AppUserOrg> userOrgs = ssoDAO.getUserOrgs(appUser.getId());
				List<Integer> associatedOrgs = new ArrayList<Integer>();
				for (AppUserOrg appUserOrg : userOrgs) {
					associatedOrgs.add(appUserOrg.getOrgId());
				}
				appUser.setAssociatedOrgs(associatedOrgs);
				
				appUser.setToken(generateToken(appUser));
				Date date = new Date();
				ZonedDateTime zdt = getZonedDateTime(date);
				LoginHistory loginHistory = new LoginHistory(appUser.getId(), loginDetails.getUserName(), loginDetails.getIpAddress(), loginDetails.getSourceApp(),
						Timestamp.valueOf(zdt.toLocalDateTime()), true, "Login Sucessfull");
				
				ssoDAO.createLoginHistory(loginHistory);
				appUser.setHistoryId(loginHistory.getId());
				return responseTranslator.translateObjectToResponseClass(appUser, errorMSG);
			}else {
				errorMSG = "Kindly make sure your credential are correct";
				return responseTranslator.translateObjectToResponseClass(null, errorMSG);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return responseTranslator.translateObjectToResponseClass(null, e.getMessage());
		}
	}
	*/
    
    @Override
	public String isUserValidLocal(LoginDetails loginDetails) {
    	//String sourceApp = appUserRepository.findByUserNameAndPassword(loginDetails.getUserName(), EncryptionUtil.encrypt(loginDetails.getPassword()));
     	//loginDetails.setSourceApp(sourceApp);
    	//System.out.println("sourceApp "+sourceApp);	
    	//System.out.println("password "+EncryptionUtil.encrypt(loginDetails.getPassword()));
		AppUserEntity appUserEntity = appUserRepository.findByLoginAndPasscode(loginDetails.getUserName(), EncryptionUtil.encrypt(loginDetails.getPassword()), loginDetails.getSourceApp()).orElseThrow(() -> new FailedToGetApplicationUserException("Kindly re-check the input"));
		// set User Organizations
		//createToken and set
		try {
			appUserEntity.setToken(generateToken(appUserEntity));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
		//create login history
		
		//return appUserEntity;
		
				
		//System.out.println(AnthenticatorUtility.jsonConvertor(ResponseEntity.ok().body(appUserEntity)));
		
        return "{"
        		+ "    \"statusCode\": 200,"
        		+ "    \"referenceAPI\": \"/user/login\","
        		+ "    \"success\": {"
        		+ "        \"result\": "+RelatisUtility.jsonConvertor(appUserEntity)+""
        		+ "    },"
        		+ "    \"failure\": {"
        		+ "        \"message\": \"\""
        		+ "    }"
        		+ "}";
        
		
	}
    
    
    /*@Override
    public String resetPcode(LoginDetails loginDetails) {
       // logger.info("Going to pass user detail {} for SSO validation.",loginDetails);
        return String.valueOf(ssoInteractor.execute(objToJsonString(loginDetails), new StringBuilder(ssoConfiguration.getBaseUrl()).append(ssoConfiguration.getLogin()).toString()));
        //check if the user valid and return token
    }*/
    
//    public AppUserEntity getAppUserByEmail(String email, String sourceApp) {
//    	
//    	AppUserEntity appUserEntity = appUserRepository.findByLoginNameAndSourceApp(email, sourceApp).orElseThrow(() -> new FailedToGetApplicationUserException("User with given email not found in the system-" + email));
//        return appUserEntity;
//    }
    public AppUserEntity getAppUserByEmail(String email, Boolean isActive) {
    	
    	AppUserEntity appUserEntity = appUserRepository.findByLoginNameAndIsActive(email, isActive).orElseThrow(() -> new FailedToGetApplicationUserException("User with given email not found in the system-" + email));
        return appUserEntity;
    }
    
    public Optional<AppUserEntity> saveAppUser(AppUserEntity appUserEntity) {

        return Optional.of(appUserRepository.save(appUserEntity));
    }

    private String objToJsonString(LoginDetails loginDetails) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.writeValueAsString(loginDetails);
        } catch (JsonProcessingException e) {
            throw new FailedToValidateUserLogin(e.getMessage());
        }
    }

	@Override
	public Optional<AppUserEntity> updateAppUser(AppUserEntity appUserEntity) {
		return Optional.of(appUserRepository.save(appUserEntity));
	}
	
	public String generateToken(AppUserEntity appUser) throws Exception {
		
		TokenUtil tokenUtil = new TokenUtil();
		
		//String identifier = EncryptionUtil.decrypt(tokenConfiguration.getIdentifier());
	
		Date date = new Date();
		ZonedDateTime zdt = RelatisUtility.getZonedDateTime(date);
		String token = tokenUtil.createJWT(UUID.randomUUID().toString(),appUser);
		System.out.println("token "+token);
		TokenDetails tokenDetails = new TokenDetails();
		tokenDetails.setCreatedDate(Timestamp.valueOf(zdt.toLocalDateTime()));
		zdt = zdt.plusMinutes(Integer.valueOf(tokenConfiguration.getTokenExpiryTimeMins()));
		tokenDetails.setExpiryDateTime(Timestamp.valueOf(zdt.toLocalDateTime()));
		tokenDetails.setToken(token);
		
		tokenDetails.setExpiryStatus(false);
		tokenDetailRepository.save(tokenDetails);
		return EncryptionUtil.encryptwithKey(token, tokenUtil.getSecondSecVal());
	}

	@Override
	public List<AppUserEntity> validateUserWithOtp(String email,String otp, Timestamp timestamp) {
		return appUserRepository.findByLoginNameAndOtp(email,otp, timestamp); 
	}

	@Override
	public List<AppUserEntity> validateOtpforReset(String otp, Timestamp timestamp) {
		return appUserRepository.findByOtp(otp, timestamp);
	}

}
