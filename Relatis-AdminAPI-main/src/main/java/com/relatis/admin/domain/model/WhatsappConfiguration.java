package com.relatis.admin.domain.model;

public class WhatsappConfiguration {

    private Long id;
    private Integer orgId;
    private String whatsappAccessToken;
    private String whatsappPhoneNumberId;
    private String whatsappApiVersion;
    private String whatsappVerifyToken;
    private String whatsappAppSecret;
    private String createdAt;
    private String updatedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getOrgId() {
        return orgId;
    }

    public void setOrgId(Integer orgId) {
        this.orgId = orgId;
    }

    public String getWhatsappAccessToken() {
        return whatsappAccessToken;
    }

    public void setWhatsappAccessToken(String whatsappAccessToken) {
        this.whatsappAccessToken = whatsappAccessToken;
    }

    public String getWhatsappPhoneNumberId() {
        return whatsappPhoneNumberId;
    }

    public void setWhatsappPhoneNumberId(String whatsappPhoneNumberId) {
        this.whatsappPhoneNumberId = whatsappPhoneNumberId;
    }

    public String getWhatsappApiVersion() {
        return whatsappApiVersion;
    }

    public void setWhatsappApiVersion(String whatsappApiVersion) {
        this.whatsappApiVersion = whatsappApiVersion;
    }

    public String getWhatsappVerifyToken() {
        return whatsappVerifyToken;
    }

    public void setWhatsappVerifyToken(String whatsappVerifyToken) {
        this.whatsappVerifyToken = whatsappVerifyToken;
    }

    public String getWhatsappAppSecret() {
        return whatsappAppSecret;
    }

    public void setWhatsappAppSecret(String whatsappAppSecret) {
        this.whatsappAppSecret = whatsappAppSecret;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }
}
