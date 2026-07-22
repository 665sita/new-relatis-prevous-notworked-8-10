package com.relatis.admin.domain.model;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.relatis.admin.infrastructure.database.entity.LicenseTermEntity;
import com.relatis.admin.infrastructure.database.entity.PaymentTermEntity;
import com.relatis.admin.infrastructure.database.entity.SubscriptionForEntity;


/**
 * This class is responsible for sharing the data between all the layers.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */

public class SubscriptionRequest {

    private Long id;

    private String organizationName;

    private String location;

    private String adminName;

    private String email;

    private String phoneNumber;

    private String authorizationkey;

    private String authenticationkey;

    private String adminId;

    private String contactPerson;

    private String address;

    private List<Integer> subscriptionFor;
    
    private Integer orgType;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private Date expirydatetime;

    private String activationstatus;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createddate;

    private String otp;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private Date otpExpiryDateTime;

    private int orgid;

    private String userId;

    private String userName;

    private String token;

    private Integer licenceTermId;
    
    private Integer paymentTermId;
    
    private LicenseTermEntity licenceTermObj;
    
    private PaymentTermEntity paymentTermObj;

    private Integer paymentStatus=1;
    
    private List<SubscriptionForEntity> subscriptions;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private Date subscriptionStartDate;
    
    private UserStatusDTO userStatus;
    
    private Boolean isTrial=false;
    
    private String country;
    
    private String teamSize;
    
    private String goal;
    
    private String industry;
    
    private String tool;
    
    private String paymentTerm;
    
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getOrganizationName() {
		return organizationName;
	}

	public void setOrganizationName(String organizationName) {
		this.organizationName = organizationName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getAdminName() {
		return adminName;
	}

	public void setAdminName(String adminName) {
		this.adminName = adminName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
    public Integer getOrgType() {
		return orgType;
	}

	public void setOrgType(Integer orgType) {
		this.orgType = orgType;
	}

	public String getAuthorizationkey() {
		return authorizationkey;
	}

	public void setAuthorizationkey(String authorizationkey) {
		this.authorizationkey = authorizationkey;
	}

	public String getAuthenticationkey() {
		return authenticationkey;
	}

	public void setAuthenticationkey(String authenticationkey) {
		this.authenticationkey = authenticationkey;
	}

	public String getAdminId() {
		return adminId;
	}

	public void setAdminId(String adminId) {
		this.adminId = adminId;
	}

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<Integer> getSubscriptionFor() {
		return subscriptionFor;
	}

	public void setSubscriptionFor(List<Integer> subscriptionFor) {
		this.subscriptionFor = subscriptionFor;
	}

	public Date getExpirydatetime() {
		return expirydatetime;
	}

	public void setExpirydatetime(Date expirydatetime) {
		this.expirydatetime = expirydatetime;
	}

	public String getActivationstatus() {
		return activationstatus;
	}

	public void setActivationstatus(String activationstatus) {
		this.activationstatus = activationstatus;
	}

	public Date getCreateddate() {
		return createddate;
	}

	public void setCreateddate(Date createddate) {
		this.createddate = createddate;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public Date getOtpExpiryDateTime() {
		return otpExpiryDateTime;
	}

	public void setOtpExpiryDateTime(Date otpExpiryDateTime) {
		this.otpExpiryDateTime = otpExpiryDateTime;
	}

	public int getOrgid() {
		return orgid;
	}

	public void setOrgid(int orgid) {
		this.orgid = orgid;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public Date getSubscriptionStartDate() {
		return subscriptionStartDate;
	}

	public void setSubscriptionStartDate(Date subscriptionStartDate) {
		this.subscriptionStartDate = subscriptionStartDate;
	}

	public Integer getLicenceTermId() {
		return licenceTermId;
	}

	public void setLicenceTermId(Integer licenceTermId) {
		this.licenceTermId = licenceTermId;
	}

	public Integer getPaymentTermId() {
		return paymentTermId;
	}

	public void setPaymentTermId(Integer paymentTermId) {
		this.paymentTermId = paymentTermId;
	}

	public PaymentTermEntity getPaymentTermObj() {
		return paymentTermObj;
	}

	public void setPaymentTermObj(PaymentTermEntity paymentTermObj) {
		this.paymentTermObj = paymentTermObj;
	}

	public void setLicenceTermObj(LicenseTermEntity licenceTermObj) {
		this.licenceTermObj = licenceTermObj;
	}

	public LicenseTermEntity getLicenceTermObj() {
		return licenceTermObj;
	}

	public Integer getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(Integer paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public List<SubscriptionForEntity> getSubscriptions() {
		return subscriptions;
	}

	public void setSubscriptions(List<SubscriptionForEntity> subscriptions) {
		this.subscriptions = subscriptions;
	}

	public UserStatusDTO getUserStatus() {
		return userStatus;
	}

	public void setUserStatus(UserStatusDTO userStatus) {
		this.userStatus = userStatus;
	}

	public Boolean getIsTrial() {
		return isTrial;
	}

	public void setIsTrial(Boolean isTrial) {
		this.isTrial = isTrial;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(String teamSize) {
		this.teamSize = teamSize;
	}

	public String getGoal() {
		return goal;
	}

	public void setGoal(String goal) {
		this.goal = goal;
	}

	public String getIndustry() {
		return industry;
	}

	public void setIndustry(String industry) {
		this.industry = industry;
	}

	public String getTool() {
		return tool;
	}

	public void setTool(String tool) {
		this.tool = tool;
	}

	public String getPaymentTerm() {
		return paymentTerm;
	}

	public void setPaymentTerm(String paymentTerm) {
		this.paymentTerm = paymentTerm;
	}

    
}
