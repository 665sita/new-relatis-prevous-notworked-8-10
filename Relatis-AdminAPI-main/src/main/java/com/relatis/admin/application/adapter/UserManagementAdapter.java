package com.relatis.admin.application.adapter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.relatis.admin.domain.model.CreatePassword;
import com.relatis.admin.domain.model.LoginDetails;
import com.relatis.admin.domain.model.ResetPassword;
import com.relatis.admin.domain.model.ResetPcode;
import com.relatis.admin.domain.service.subscription.UserLoginValidationService;



@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserManagementAdapter {

    private static final Logger logger = LoggerFactory.getLogger(UserManagementAdapter.class);

    UserLoginValidationService userLoginValidationService;

    public UserManagementAdapter(UserLoginValidationService userLoginValidationService) {
        this.userLoginValidationService = userLoginValidationService;
    }
 
//    
//    @PostMapping("/createAdmin")
//	public ResponseEntity<Object> createAdmin(@RequestBody AppUser createAdmin) {
//    	
//    	logger.info(": :Received user create request: :"+createAdmin);
//        return ResponseEntity.ok().contentType(MediaType.TEXT_PLAIN).body(userLoginValidationService.createAdmin(createAdmin));
//    	
//	}

    @PostMapping("/login")
    public ResponseEntity<Object> userLogin(@RequestBody LoginDetails loginDetails) {
        logger.info(": :Received user login request: :");
        return ResponseEntity.ok().body(userLoginValidationService.userLogin(loginDetails));
    }
    
    @PostMapping("/resetPCodeValidate")
	public ResponseEntity<Object> resetPCodeValidate(@RequestBody ResetPcode resetPcode) {
    	
    	logger.info(": :Received user password reset request: :"+resetPcode);
        return ResponseEntity.ok().contentType(MediaType.TEXT_PLAIN).body(userLoginValidationService.resetPCodeValidate(resetPcode));
    	
	}
    
    @PostMapping("/createPassword")
	public ResponseEntity<Object> createPassword(@RequestBody CreatePassword createPassword) {
    	
    	logger.info(": :Received user password create password: :"+createPassword);
        return ResponseEntity.ok().contentType(MediaType.TEXT_PLAIN).body(userLoginValidationService.createPassword(createPassword));
    	
	}
    
    @PostMapping("/resetPassword")
	public ResponseEntity<Object> resetPassword(@RequestBody ResetPassword resetPassword) {
    	
    	logger.info(": :Received user password reset password: :"+resetPassword);
        return ResponseEntity.ok().contentType(MediaType.TEXT_PLAIN).body(userLoginValidationService.resetPassword(resetPassword));
    	
	}
}
