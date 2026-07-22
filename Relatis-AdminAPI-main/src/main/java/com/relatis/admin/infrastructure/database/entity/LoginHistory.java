package com.relatis.admin.infrastructure.database.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name = "relatis_loginhistory")
public class LoginHistory {

	private String sourceApp;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id")
	private Integer id;

	@Column(name = "appuserid")
	private Integer appUserId;

	@Column(name = "username")
	private String userName;

	@Column(name = "ipaddress")
	private String ipAddress;

	@Column(name = "logintime")
	private Timestamp loginTime;

	@Column(name = "loginstatus")
	private Boolean loginStatus;

	@Column(name = "loginmessage")
	private String loginMessage;

	@Column(name = "logouttime")
	private Timestamp logoutTime;

	@Column(name = "logoutstatus")
	private Boolean logoutStatus;

	@Column(name = "logoutmessage")
	private String logoutMessage;

	public LoginHistory(Integer appUserId, String userName, String ipAddress, String sourceApp, Timestamp loginTime,
			Boolean loginStatus, String loginMessage) {
		super();
		this.appUserId = appUserId;
		this.userName = userName;
		this.ipAddress = ipAddress;
		this.loginTime = loginTime;
		this.loginStatus = loginStatus;
		this.loginMessage = loginMessage;
		this.sourceApp = sourceApp;
	}

	public LoginHistory() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Column(name = "sourceapp")
	public String getSourceApp() {
		return sourceApp;
	}

	public void setSourceApp(String sourceApp) {
		this.sourceApp = sourceApp;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getAppUserId() {
		return appUserId;
	}

	public void setAppUserId(Integer appUserId) {
		this.appUserId = appUserId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public Timestamp getLoginTime() {
		return loginTime;
	}

	public void setLoginTime(Timestamp loginTime) {
		this.loginTime = loginTime;
	}

	public Boolean getLoginStatus() {
		return loginStatus;
	}

	public void setLoginStatus(Boolean loginStatus) {
		this.loginStatus = loginStatus;
	}

	public String getLoginMessage() {
		return loginMessage;
	}

	public void setLoginMessage(String loginMessage) {
		this.loginMessage = loginMessage;
	}

	public Timestamp getLogoutTime() {
		return logoutTime;
	}

	public void setLogoutTime(Timestamp logoutTime) {
		this.logoutTime = logoutTime;
	}

	public Boolean getLogoutStatus() {
		return logoutStatus;
	}

	public void setLogoutStatus(Boolean logoutStatus) {
		this.logoutStatus = logoutStatus;
	}

	public String getLogoutMessage() {
		return logoutMessage;
	}

	public void setLogoutMessage(String logoutMessage) {
		this.logoutMessage = logoutMessage;
	}
	
	

}
