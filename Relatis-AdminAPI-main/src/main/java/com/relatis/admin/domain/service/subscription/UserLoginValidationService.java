package com.relatis.admin.domain.service.subscription;

import java.sql.Timestamp;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.CreatePassword;
import com.relatis.admin.domain.model.LoginDetails;
import com.relatis.admin.domain.model.ResetPassword;
import com.relatis.admin.domain.model.ResetPcode;
import com.relatis.admin.domain.service.MessageService;
import com.relatis.admin.domain.port.incoming.user.ValidateUserLogin;
import com.relatis.admin.domain.port.outgoing.user.GetAppUserByEmailPort;
import com.relatis.admin.domain.port.outgoing.user.UpdateAppUserPort;
import com.relatis.admin.domain.port.outgoing.user.ValidateUserLoginPort;
import com.relatis.admin.infrastructure.database.entity.AppUserEntity;
import com.relatis.admin.infrastructure.util.EmailSender;
import com.relatis.admin.infrastructure.util.EncryptionUtil;

import jakarta.mail.MessagingException;

/**
 * This class is responsible for validating user credentials and generate unique token for the further communication in the system.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */
@Service
public class UserLoginValidationService implements ValidateUserLogin {

    private ValidateUserLoginPort validateUserLoginPort;
    private UpdateAppUserPort updateAppUserPort;
    private EmailSender emailSender;
    private GetAppUserByEmailPort getAppUserByEmailPort;
    private MessageService messageService;

    public UserLoginValidationService(ValidateUserLoginPort validateUserLoginPort, GetAppUserByEmailPort getAppUserByEmailPort, UpdateAppUserPort updateAppUserPort, EmailSender emailSender, MessageService messageService) {
        this.validateUserLoginPort = validateUserLoginPort;
        this.updateAppUserPort = updateAppUserPort;
        this.getAppUserByEmailPort =getAppUserByEmailPort;
        this.emailSender = emailSender;
        this.messageService = messageService;
    }
    /*
    @Override
    public String execute(LoginDetails loginDetails) {
    	loginDetails.setSourceApp("RELATISBase-Admin");
        return validateUserLoginPort.isUserValid(loginDetails);
    }
    */
    @Override
    public String userLogin(LoginDetails loginDetails) {
    	//loginDetails.setSourceApp("RELATIS-Admin");
        return validateUserLoginPort.isUserValidLocal(loginDetails);
    }
    
    private ZonedDateTime getZonedDateTime(Date utilDate) {
		return ZonedDateTime.ofInstant(utilDate.toInstant(), ZoneId.of("UTC"));
	}
    
    @Override
    public String resetPCodeValidate(ResetPcode resetPcode) {
    	
   		try {
			Date date = new Date();
			ZonedDateTime zdt = getZonedDateTime(date);
			//AppUserEntity appUser = getAppUserByEmailPort.getAppUserByEmail(resetPcode.getEmail(),"RELATIS-Admin");
			AppUserEntity appUser = getAppUserByEmailPort.getAppUserByEmail(resetPcode.getEmail(), true);
			
			String value = getRandomNumberString();
			appUser.setOtp(value);
			zdt = zdt.plusHours(2);
			appUser.setOtpExpiryDatetime(Timestamp.valueOf(zdt.toLocalDateTime()));
			updateAppUserPort.updateAppUser(appUser);
			String emailSub = messageService.getMessage("email.reset.otp.subject", null, null);
			String emailBody = messageService.getMessage("email.reset.otp.body", new Object[]{appUser.getFullName(), value}, null);
		
			emailSender.sendMail(appUser.getLoginName(),emailBody,emailSub);
			
		} catch (MessagingException e) {
			e.printStackTrace();
			return "{\"statusCode\":500,\"referenceAPI\":\"/RELATISBase/user/resetPCodeValidate\",\"success\":{\"result\":{\"value\":\"\"}},\"failure\":{\"message\":\"Unable to send OTP at the moment, Please try later.\"}}";
		}
   		return "{\"statusCode\":200,\"referenceAPI\":\"/RELATISBase/user/resetPCodeValidate\",\"success\":{\"result\":{\"value\":\"OTP sent to your mail successfully.\"}},\"failure\":{\"message\":\"\"}}";
    }
    
    
    @Override
	public String createPassword(CreatePassword objInputs) {
		String errorMSG = null;
		try {

			Date date = new Date();
			ZonedDateTime zdt = getZonedDateTime(date);

			//validate just OTP
			List<AppUserEntity> appUserList = validateUserLoginPort.validateUserWithOtp(objInputs.getEmail(),objInputs.getOtp(), Timestamp.valueOf(zdt.toLocalDateTime()));
			AppUserEntity appUser = null;

			if (appUserList.isEmpty() || appUserList.size()>1) {
				return "{\"statusCode\":200,\"referenceAPI\":\"/RELATISBase/user/createPassword\",\"success\":{\"result\":{\"value\":\"Invalid OTP, Password creation failed.\"}},\"failure\":{\"message\":\"\"}}";
			} else {
				appUser = appUserList.get(0);
			}

			appUser.setPasscode(EncryptionUtil.encrypt(objInputs.getPassword()));
			updateAppUserPort.updateAppUser(appUser);
			return "{\"statusCode\":200,\"referenceAPI\":\"/RELATISBase/user/createPassword\",\"success\":{\"result\":{\"value\":\"Password created Successfully.\"}},\"failure\":{\"message\":\"\"}}";
			
		} catch (Exception e) {
			e.printStackTrace();
			return "{\"statusCode\":500,\"referenceAPI\":\"/RELATISBase/user/createPassword\",\"success\":{\"result\":{\"value\":\"\"}},\"failure\":{\"message\":\""+e.getMessage()+"\"}}";
		}
	}
    
    private String getRandomNumberString() {
	    Random rnd = new Random();
	    int number = rnd.nextInt(999999);
	    return String.format("%06d", number);
	}
    
	@Override
	public String resetPassword(ResetPassword objInputs) {
			
		String errorMSG = null;
		try {

			Date date = new Date();
			ZonedDateTime zdt = getZonedDateTime(date);

			//validate just OTP
			List<AppUserEntity> appUsers = validateUserLoginPort.validateOtpforReset(objInputs.getOtp(), Timestamp.valueOf(zdt.toLocalDateTime()));
			AppUserEntity appUser = null;

			if (appUsers.isEmpty() || appUsers.size()>1) {
				return "{\"statusCode\":200,\"referenceAPI\":\"/RELATISBase/user/createPassword\",\"success\":{\"result\":{\"value\":\"Invalid OTP, Password creation failed.\"}},\"failure\":{\"message\":\"\"}}";
			} else {
				appUser = appUsers.get(0);
			}

			if(objInputs.getNewPassword().equals(objInputs.getConfirmPassword())) {
			appUser.setPasscode(EncryptionUtil.encrypt(objInputs.getConfirmPassword()));
			updateAppUserPort.updateAppUser(appUser);
			return "{\"statusCode\":200,\"referenceAPI\":\"/RELATISBase/user/createPassword\",\"success\":{\"result\":{\"value\":\"Password created Successfully.\"}},\"failure\":{\"message\":\"\"}}";
			}
		    return "{\"statusCode\":200,\"referenceAPI\":\"/RELATISBase/user/createPassword\",\"success\":{\"result\":{\"value\":\"Invalid password, Password creation failed.\"}},\"failure\":{\"message\":\"\"}}";
		} catch (Exception e) {
			e.printStackTrace();
			return "{\"statusCode\":500,\"referenceAPI\":\"/RELATISBase/user/createPassword\",\"success\":{\"result\":{\"value\":\"\"}},\"failure\":{\"message\":\""+e.getMessage()+"\"}}";
		}
	}
		
	
	
//	if (objDomain.getPasscode() != null
//	&& !EncryptUserCredential.encrypt(objDomain.getPasscode(), secretKet).equals(existingUser.getPasscode())) {
//pwd = objDomain.getPasscode();
//objDomain.setPasscode(EncryptUserCredential.encrypt(pwd, secretKet));
//objDomain.setPasscodeStatus(existingUser.getPasscodeStatus());
//}

//
//@Override
//public ResponseClass createDepartment(Department objInputs) {
//String errorMSG = null;
//try {			
//	Department department = new Department();
//	
//	Date date = new Date();
//	ZonedDateTime zdt = getZonedDateTime(date);
//	department.setCreatedDate(Timestamp.valueOf(zdt.toLocalDateTime()));
//	department.setUpdatedDate(Timestamp.valueOf(zdt.toLocalDateTime()));
//	department.setBranchId(objInputs.getBranchId());
//	department.setOrgId(objInputs.getOrgId());
//	department.setCreatedBy(objInputs.getCreatedBy());
//	department.setIsActive(objInputs.getIsActive());
//	department.setIsDeleted(objInputs.getIsDeleted());
//	department.setName(objInputs.getName());
//	department.setToken(objInputs.getToken());
//	department.setUpdatedBy(objInputs.getUpdatedBy());
//	
//	if (objInputs.getId() != null && objInputs.getId() > 0) {
//		department = relatisBaseDAO.getDepartment(objInputs.getId());
//        if (department == null) {
//            return responseTranslator.translateObjectToResponseClass(null, "Deparment not found.");
//        }
//        department.setUpdatedBy(objInputs.getUpdatedBy());
//        department.setUpdatedDate(Timestamp.valueOf(zdt.toLocalDateTime()));		
//	}	
//	relatisBaseDAO.createDepartment(department);
//	return responseTranslator.translateObjectToResponseClass(department, errorMSG);
//} catch (Exception e) {
//	e.printStackTrace();
//	return responseTranslator.translateObjectToResponseClass(null, e.getMessage());
//}
//}
	
//	@Override
//	public String createAdmin(AppUser objInputs) {
//		String errorMSG = null;
//		try {
//			
//			Date date = new Date();
//			ZonedDateTime zdt = getZonedDateTime(date);
//		
//	} catch (Exception e) {
//		e.printStackTrace();
//		return "{\"statusCode\":500,\"referenceAPI\":\"/RELATISBase/user/createPassword\",\"success\":{\"result\":{\"value\":\"\"}},\"failure\":{\"message\":\""+e.getMessage()+"\"}}";
//	}
//}
	
}
