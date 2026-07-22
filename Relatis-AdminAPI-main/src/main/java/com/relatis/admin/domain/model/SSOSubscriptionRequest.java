package com.relatis.admin.domain.model;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * This class is responsible for sharing the data between application to SSO.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SSOSubscriptionRequest {

    private String organizationName;

    private String location;

    private String adminName;

    private String email;

    private String phoneNumber;

    private Integer licenceTermId;

    private String subscriptionFor;

    private String token;
    
    private Integer orgType;
    
    private Date expirydatetime;
    
    private Integer subscriptionActivation;
    
    private String sourceApp;
    
    private Integer paymentTermId;
    
    private Boolean isTrial=false;
    
    public Integer getSubscriptionActivation() {
		return subscriptionActivation;
	}

	public void setSubscriptionActivation(Integer subscriptionActivation) {
		this.subscriptionActivation = subscriptionActivation;
	}

    
	public Date getExpirydatetime() {
		return expirydatetime;
	}

	public void setExpirydatetime(Date expirydatetime) {
		this.expirydatetime = expirydatetime;
	}

	public Integer getOrgType() {
		return orgType;
	}

	public void setOrgType(Integer orgType) {
		this.orgType = orgType;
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

	public String getSubscriptionFor() {
		return subscriptionFor;
	}

	public void setSubscriptionFor(String subscriptionFor) {
		this.subscriptionFor = subscriptionFor;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getSourceApp() {
		return sourceApp;
	}

	public void setSourceApp(String sourceApp) {
		this.sourceApp = sourceApp;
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

	public Boolean getIsTrial() {
		return isTrial;
	}

	public void setIsTrial(Boolean isTrial) {
		this.isTrial = isTrial;
	}

    

}
