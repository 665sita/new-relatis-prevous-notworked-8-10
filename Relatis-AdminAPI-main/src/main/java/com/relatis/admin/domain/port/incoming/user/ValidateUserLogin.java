package com.relatis.admin.domain.port.incoming.user;

import com.relatis.admin.domain.model.CreatePassword;
import com.relatis.admin.domain.model.LoginDetails;
import com.relatis.admin.domain.model.ResetPassword;
import com.relatis.admin.domain.model.ResetPcode;

public interface ValidateUserLogin {
    //String execute(LoginDetails loginDetails);
    String userLogin(LoginDetails loginDetails);
    
    String resetPCodeValidate(ResetPcode resetPcode);

	String createPassword(CreatePassword createPassword);
	
	String resetPassword(ResetPassword resetPassword);
}
