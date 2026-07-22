package com.relatis.admin.domain.model;

import lombok.Data;

@Data
public class LoginDetails {

    String userName;
    String password;
    String ipAddress;
    //String sourceApp = "RELATIS-Admin";
    String sourceApp;
    
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getIpAddress() {
		return ipAddress;
	}
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	public String getSourceApp() {
		return sourceApp;
	}
	public void setSourceApp(String sourceApp) {
		this.sourceApp = sourceApp;
	}
    
    
}
