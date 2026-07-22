package com.relatis.admin.infrastructure.database.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="relatis_appuser")
public class AppUserEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	//@Column(name = "Id")
	private Integer id;
	
	@Column(name = "userid")
	private String userId;
	
	@Column(name = "loginname", nullable=true)
	private String loginName;
	
	@Column(name = "passcode", nullable=true)
	private String passcode;
	
	@Column(name = "passcodestatus", nullable=true)
	private Boolean passcodeStatus;
	
	@Column(name = "isactive", nullable=true)
	private Boolean isActive;
	
	@Column(name = "createddate", updatable = false)
	@JsonFormat(pattern = "dd-MM-yyyy")
	private Timestamp createdDate;
	
	@Column(name = "createdby",updatable = false)
	private Integer createdBy;
	
	@Column(name = "updateddate")
	@JsonFormat(pattern = "dd-MM-yyyy")
	private Timestamp updatedDate;
	
	@Column(name = "updatedby")
	private Integer updatedBy;
	
	@JsonIgnore
	@Column(name = "otp", nullable=true)
	String otp;
	
	@JsonIgnore
	@Column(name = "otpexpirydatetime", nullable=true) 
	Timestamp otpExpiryDatetime;
	
	@Column(name = "isdeleted", nullable=true)
	private Boolean isDeleted;
		
	@Column(name = "fullname", nullable=true) 
	private String fullName; 
	
	@Column(name = "gender", nullable=true)
	Integer gender;
	
	@Column(name = "contactno", nullable=true)
	String contactNo;
	
	@Column(name = "sourceapp", nullable=true)
	String sourceApp;

	//@JsonProperty(access = Access.WRITE_ONLY)
	@Transient
	String token;
	
	@Column(name = "org_id", nullable=true)
	private Integer orgId;
	
	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getLoginName() {
		return loginName.toLowerCase();
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public String getPasscode() {
		return passcode;
	}

	public void setPasscode(String passcode) {
		this.passcode = passcode;
	}

	public Boolean getPasscodeStatus() {
		return passcodeStatus;
	}

	public void setPasscodeStatus(Boolean passcodeStatus) {
		this.passcodeStatus = passcodeStatus;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public Timestamp getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Timestamp createdDate) {
		this.createdDate = createdDate;
	}

	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	public Timestamp getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Timestamp updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Integer getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(Integer updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public Timestamp getOtpExpiryDatetime() {
		return otpExpiryDatetime;
	}

	public void setOtpExpiryDatetime(Timestamp otpExpiryDatetime) {
		this.otpExpiryDatetime = otpExpiryDatetime;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public Integer getGender() {
		return gender;
	}

	public void setGender(Integer gender) {
		this.gender = gender;
	}

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	public String getSourceApp() {
		return sourceApp;
	}

	public void setSourceApp(String sourceApp) {
		this.sourceApp = sourceApp;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public Integer getOrgId() {
		return orgId;
	}

	public void setOrgId(Integer orgId) {
		this.orgId = orgId;
	}
	
}
