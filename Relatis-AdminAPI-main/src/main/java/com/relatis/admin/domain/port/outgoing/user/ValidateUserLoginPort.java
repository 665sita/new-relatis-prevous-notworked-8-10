package com.relatis.admin.domain.port.outgoing.user;

import java.sql.Timestamp;
import java.util.List;

import com.relatis.admin.domain.model.LoginDetails;
import com.relatis.admin.infrastructure.database.entity.AppUserEntity;

public interface ValidateUserLoginPort {

    String isUserValid(LoginDetails loginDetails);
    
    String isUserValidLocal(LoginDetails loginDetails);
    
	List<AppUserEntity> validateUserWithOtp(String email, String otp, Timestamp timestamp);
	
	List<AppUserEntity> validateOtpforReset(String otp, Timestamp timestamp);

}
