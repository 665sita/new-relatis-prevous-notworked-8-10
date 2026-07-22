package com.relatis.admin.infrastructure.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "whatsapp_configuration")
public class WhatsappConfigurationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "org_id", nullable = false)
    private Integer orgId;

    @Column(name = "whatsapp_access_token", length = 2048)
    private String whatsappAccessToken;

    @Column(name = "whatsapp_phone_number_id")
    private String whatsappPhoneNumberId;

    @Column(name = "whatsapp_api_version")
    private String whatsappApiVersion;

    @Column(name = "whatsapp_verify_token", length = 2048)
    private String whatsappVerifyToken;

    @Column(name = "whatsapp_app_secret", length = 2048)
    private String whatsappAppSecret;

    @Column(name = "created_at")
    private String createdAt;

    @Column(name = "updated_at")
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
