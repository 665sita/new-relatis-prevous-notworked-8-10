package com.relatis.admin.infrastructure.database.entity;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;

/**
 * This entity will handle all the subscription details
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */
@Entity
@Table(name = "subscriptionrequest", schema = "admin")
public class SubscriptionRequestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "organizationName", nullable = true)
    private String organizationName;

    @Column(name = "Location", nullable = true)
    private String location;

    @Column(name = "AdminName", nullable = false)
    private String adminName;

    @Column(name = "ContactPerson", nullable = false)
    private String contactPerson;

    @Column(name = "Address")
    private String address;

    @Column(name = "AdminId", nullable = true)
    private String adminId;

    @Column(name = "SubscriptionFor", nullable = false)
    private String subscriptionFor;

    @Column(name = "Email", nullable = false)
    private String email;

    @Column(name = "PhoneNumber", nullable = true)
    private String phoneNumber;

    @Column(name = "Authorizationkey", nullable = true)
    private String authorizationkey;

    @Column(name = "Authenticationkey", nullable = true)
    private String authenticationkey;

    @Column(name = "Expirydatetime", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date expirydatetime;

    @Column(name = "Activationstatus", nullable = true)
    private int activationstatus;

    @Column(name = "Createddate", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createddate;

    @Column(name = "OTP", nullable = true)
    private String otp;

    @Column(name = "OTPExpiryDateTime", nullable = true)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date otpExpiryDateTime;

    @Column(name = "Orgid", nullable = true)
    private int orgid;

    @Column(name = "UserId", nullable = true)
    private String userId;

    @Column(name = "UserName", nullable = true)
    private String userName;
    
    @Column(name = "OrgType", nullable = true)
    private Integer orgType;

	@Column(name = "licenceTermId")
    private Integer licenceTermId=1;

	@Column(name = "paymentTermId")
    private Integer paymentTermId=1;

	@Column(name = "paymentStatus")
    private Integer paymentStatus=1; 
    
	@Transient
    private String token;
	
    @Column(name = "SubscriptionStartDate", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date subscriptionStartDate;	

    @Column(name = "tenant_schema", nullable = true)
    private String tenantSchema;
    

    @Column(name = "token_count", nullable = true)
    private Integer tokenCount=1000;

    @Column(name = "isTrial", nullable = true)
    private Boolean isTrial=false;

    @Column(name = "country")
    private String country;

    @Column(name = "teamSize")
    private String teamSize;

    @Column(name = "goal")
    private String goal;

    @Column(name = "industry")
    private String industry;

    @Column(name = "tool")
    private String tool;
    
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
	
    public Integer getOrgType() {
		return orgType;
	}

	public void setOrgType(Integer orgType) {
		this.orgType = orgType;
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

	public String getAdminId() {
		return adminId;
	}

	public void setAdminId(String adminId) {
		this.adminId = adminId;
	}

	public String getSubscriptionFor() {
		return subscriptionFor;
	}

	public void setSubscriptionFor(String subscriptionFor) {
		this.subscriptionFor = subscriptionFor;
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

	public Date getExpirydatetime() {
		return expirydatetime;
	}

	public void setExpirydatetime(Date expirydatetime) {
		this.expirydatetime = expirydatetime;
	}

	public int getActivationstatus() {
		return activationstatus;
	}

	public void setActivationstatus(int activationstatus) {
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

	public Integer getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(Integer paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public String getTenantSchema() {
		return tenantSchema;
	}

	public void setTenantSchema(String tenantSchema) {
		this.tenantSchema = tenantSchema;
	}

	public Integer getTokenCount() {
		return tokenCount;
	}

	public void setTokenCount(Integer tokenCount) {
		this.tokenCount = tokenCount;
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
    
}
