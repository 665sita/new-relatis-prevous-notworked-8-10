package com.relatis.admin.infrastructure.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "organization_configuration")
public class OrganizationConfigurationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "org_id", nullable = false)
    private Integer orgId;

    @Column(name = "max_page_size")
    private Integer maxPageSize;

    @Column(name = "message_polling_frequency")
    private Integer messagePollingFrequency;

    @Column(name = "date_format")
    private String dateFormat;

    @Column(name = "default_case_priority")
    private String defaultCasePriority;

    @Column(name = "default_case_type")
    private String defaultCaseType;

    @Column(name = "message_action_time_limit")
    private String messageActionTimeLimit;

    @Column(name = "message_sla_alert_threshold")
    private String messageSlaAlertThreshold;

    @Column(name = "case_closure_time_limit")
    private String caseClosureTimeLimit;

    @Column(name = "case_sla_alert_threshold")
    private String caseSlaAlertThreshold;

    @Column(name = "enable_notifications")
    private Boolean enableNotifications;

    @Column(name = "enable_email_notifications")
    private Boolean enableEmailNotifications;

    @Column(name = "message_auto_reply")
    private Boolean messageAutoReply;

    @Column(name = "allow_case_event_trigger")
    private Boolean allowCaseEventTrigger;

    @Column(name = "auto_reply_type")
    private String autoReplyType;

    @Column(name = "allow_data_export")
    private Boolean allowDataExport;

    @Column(name = "ai_sentiment_analysis")
    private Boolean aiSentimentAnalysis;

    @Column(name = "ai_severity_analysis")
    private Boolean aiSeverityAnalysis;

    @Column(name = "ai_audio_transcription")
    private Boolean aiAudioTranscription;

    @Column(name = "organization_logo_url")
    private String organizationLogoUrl;

    @Column(name = "add_case_detail_to_ai_learning")
    private Boolean addCaseDetailToAILearning;

    @Column(name = "ai_update_for_message_severity")
    private Boolean aiUpdateForMessageSeverity;

    @Column(name = "ai_update_for_sentiment")
    private Boolean aiUpdateForSentiment;

    @Column(name = "ai_update_for_severity")
    private Boolean aiUpdateForSeverity;

    @Column(name = "allow_ai_audio_transcribe")
    private Boolean allowAiAudioTranscribe;

    @Column(name = "allow_case_event")
    private Boolean allowCaseEvent;

    @Column(name = "allow_update_customer")
    private Boolean allowUpdateCustomer;

    @Column(name = "base_case_alert_time")
    private Integer baseCaseAlertTime;

    @Column(name = "base_case_closure_time_limit")
    private Integer baseCaseClosureTimeLimit;

    @Column(name = "base_message_action_time_limit")
    private Integer baseMessageActionTimeLimit;

    @Column(name = "base_message_alert_time")
    private Integer baseMessageAlertTime;

    @Column(name = "branch_id")
    private Integer branchId;

    @Column(name = "default_language")
    private String defaultLanguage;

    @Column(name = "enable_reply_followup")
    private Boolean enableReplyFollowup;

    @Column(name = "feedback_mode")
    private Integer feedbackMode;

    @Column(name = "max_case_work_space")
    private Integer maxCaseWorkSpace;

    @Column(name = "max_spam_identification_value")
    private Integer maxSpamIdentificationValue;

    @Column(name = "min_spam_identification_value")
    private Integer minSpamIdentificationValue;

    @Column(name = "rai_criticality_threshold")
    private Integer raiCriticalityThreshold;

    @Column(name = "theme_preference")
    private String themePreference;

    @Column(name = "updated_by")
    private String updatedBy;

    @Column(name = "updated_date")
    private String updatedDate;

    @Column(name = "enable_filter_email")
    private Boolean enableFilterEmail;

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

    public Integer getMaxPageSize() {
        return maxPageSize;
    }

    public void setMaxPageSize(Integer maxPageSize) {
        this.maxPageSize = maxPageSize;
    }

    public Integer getMessagePollingFrequency() {
        return messagePollingFrequency;
    }

    public void setMessagePollingFrequency(Integer messagePollingFrequency) {
        this.messagePollingFrequency = messagePollingFrequency;
    }

    public String getDateFormat() {
        return dateFormat;
    }

    public void setDateFormat(String dateFormat) {
        this.dateFormat = dateFormat;
    }

    public String getDefaultCasePriority() {
        return defaultCasePriority;
    }

    public void setDefaultCasePriority(String defaultCasePriority) {
        this.defaultCasePriority = defaultCasePriority;
    }

    public String getDefaultCaseType() {
        return defaultCaseType;
    }

    public void setDefaultCaseType(String defaultCaseType) {
        this.defaultCaseType = defaultCaseType;
    }

    public String getMessageActionTimeLimit() {
        return messageActionTimeLimit;
    }

    public void setMessageActionTimeLimit(String messageActionTimeLimit) {
        this.messageActionTimeLimit = messageActionTimeLimit;
    }

    public String getMessageSlaAlertThreshold() {
        return messageSlaAlertThreshold;
    }

    public void setMessageSlaAlertThreshold(String messageSlaAlertThreshold) {
        this.messageSlaAlertThreshold = messageSlaAlertThreshold;
    }

    public String getCaseClosureTimeLimit() {
        return caseClosureTimeLimit;
    }

    public void setCaseClosureTimeLimit(String caseClosureTimeLimit) {
        this.caseClosureTimeLimit = caseClosureTimeLimit;
    }

    public String getCaseSlaAlertThreshold() {
        return caseSlaAlertThreshold;
    }

    public void setCaseSlaAlertThreshold(String caseSlaAlertThreshold) {
        this.caseSlaAlertThreshold = caseSlaAlertThreshold;
    }

    public Boolean getEnableNotifications() {
        return enableNotifications;
    }

    public void setEnableNotifications(Boolean enableNotifications) {
        this.enableNotifications = enableNotifications;
    }

    public Boolean getEnableEmailNotifications() {
        return enableEmailNotifications;
    }

    public void setEnableEmailNotifications(Boolean enableEmailNotifications) {
        this.enableEmailNotifications = enableEmailNotifications;
    }

    public Boolean getMessageAutoReply() {
        return messageAutoReply;
    }

    public void setMessageAutoReply(Boolean messageAutoReply) {
        this.messageAutoReply = messageAutoReply;
    }

    public Boolean getAllowCaseEventTrigger() {
        return allowCaseEventTrigger;
    }

    public void setAllowCaseEventTrigger(Boolean allowCaseEventTrigger) {
        this.allowCaseEventTrigger = allowCaseEventTrigger;
    }

    public String getAutoReplyType() {
        return autoReplyType;
    }

    public void setAutoReplyType(String autoReplyType) {
        this.autoReplyType = autoReplyType;
    }

    public Boolean getAllowDataExport() {
        return allowDataExport;
    }

    public void setAllowDataExport(Boolean allowDataExport) {
        this.allowDataExport = allowDataExport;
    }

    public Boolean getAiSentimentAnalysis() {
        return aiSentimentAnalysis;
    }

    public void setAiSentimentAnalysis(Boolean aiSentimentAnalysis) {
        this.aiSentimentAnalysis = aiSentimentAnalysis;
    }

    public Boolean getAiSeverityAnalysis() {
        return aiSeverityAnalysis;
    }

    public void setAiSeverityAnalysis(Boolean aiSeverityAnalysis) {
        this.aiSeverityAnalysis = aiSeverityAnalysis;
    }

    public Boolean getAiAudioTranscription() {
        return aiAudioTranscription;
    }

    public void setAiAudioTranscription(Boolean aiAudioTranscription) {
        this.aiAudioTranscription = aiAudioTranscription;
    }

    public String getOrganizationLogoUrl() {
        return organizationLogoUrl;
    }

    public void setOrganizationLogoUrl(String organizationLogoUrl) {
        this.organizationLogoUrl = organizationLogoUrl;
    }

    public Boolean getAddCaseDetailToAILearning() {
        return addCaseDetailToAILearning;
    }

    public void setAddCaseDetailToAILearning(Boolean addCaseDetailToAILearning) {
        this.addCaseDetailToAILearning = addCaseDetailToAILearning;
    }

    public Boolean getAiUpdateForMessageSeverity() {
        return aiUpdateForMessageSeverity;
    }

    public void setAiUpdateForMessageSeverity(Boolean aiUpdateForMessageSeverity) {
        this.aiUpdateForMessageSeverity = aiUpdateForMessageSeverity;
    }

    public Boolean getAiUpdateForSentiment() {
        return aiUpdateForSentiment;
    }

    public void setAiUpdateForSentiment(Boolean aiUpdateForSentiment) {
        this.aiUpdateForSentiment = aiUpdateForSentiment;
    }

    public Boolean getAiUpdateForSeverity() {
        return aiUpdateForSeverity;
    }

    public void setAiUpdateForSeverity(Boolean aiUpdateForSeverity) {
        this.aiUpdateForSeverity = aiUpdateForSeverity;
    }

    public Boolean getAllowAiAudioTranscribe() {
        return allowAiAudioTranscribe;
    }

    public void setAllowAiAudioTranscribe(Boolean allowAiAudioTranscribe) {
        this.allowAiAudioTranscribe = allowAiAudioTranscribe;
    }

    public Boolean getAllowCaseEvent() {
        return allowCaseEvent;
    }

    public void setAllowCaseEvent(Boolean allowCaseEvent) {
        this.allowCaseEvent = allowCaseEvent;
    }

    public Boolean getAllowUpdateCustomer() {
        return allowUpdateCustomer;
    }

    public void setAllowUpdateCustomer(Boolean allowUpdateCustomer) {
        this.allowUpdateCustomer = allowUpdateCustomer;
    }

    public Integer getBaseCaseAlertTime() {
        return baseCaseAlertTime;
    }

    public void setBaseCaseAlertTime(Integer baseCaseAlertTime) {
        this.baseCaseAlertTime = baseCaseAlertTime;
    }

    public Integer getBaseCaseClosureTimeLimit() {
        return baseCaseClosureTimeLimit;
    }

    public void setBaseCaseClosureTimeLimit(Integer baseCaseClosureTimeLimit) {
        this.baseCaseClosureTimeLimit = baseCaseClosureTimeLimit;
    }

    public Integer getBaseMessageActionTimeLimit() {
        return baseMessageActionTimeLimit;
    }

    public void setBaseMessageActionTimeLimit(Integer baseMessageActionTimeLimit) {
        this.baseMessageActionTimeLimit = baseMessageActionTimeLimit;
    }

    public Integer getBaseMessageAlertTime() {
        return baseMessageAlertTime;
    }

    public void setBaseMessageAlertTime(Integer baseMessageAlertTime) {
        this.baseMessageAlertTime = baseMessageAlertTime;
    }

    public Integer getBranchId() {
        return branchId;
    }

    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
    }

    public String getDefaultLanguage() {
        return defaultLanguage;
    }

    public void setDefaultLanguage(String defaultLanguage) {
        this.defaultLanguage = defaultLanguage;
    }

    public Boolean getEnableReplyFollowup() {
        return enableReplyFollowup;
    }

    public void setEnableReplyFollowup(Boolean enableReplyFollowup) {
        this.enableReplyFollowup = enableReplyFollowup;
    }

    public Integer getFeedbackMode() {
        return feedbackMode;
    }

    public void setFeedbackMode(Integer feedbackMode) {
        this.feedbackMode = feedbackMode;
    }

    public Integer getMaxCaseWorkSpace() {
        return maxCaseWorkSpace;
    }

    public void setMaxCaseWorkSpace(Integer maxCaseWorkSpace) {
        this.maxCaseWorkSpace = maxCaseWorkSpace;
    }

    public Integer getMaxSpamIdentificationValue() {
        return maxSpamIdentificationValue;
    }

    public void setMaxSpamIdentificationValue(Integer maxSpamIdentificationValue) {
        this.maxSpamIdentificationValue = maxSpamIdentificationValue;
    }

    public Integer getMinSpamIdentificationValue() {
        return minSpamIdentificationValue;
    }

    public void setMinSpamIdentificationValue(Integer minSpamIdentificationValue) {
        this.minSpamIdentificationValue = minSpamIdentificationValue;
    }

    public Integer getRaiCriticalityThreshold() {
        return raiCriticalityThreshold;
    }

    public void setRaiCriticalityThreshold(Integer raiCriticalityThreshold) {
        this.raiCriticalityThreshold = raiCriticalityThreshold;
    }

    public String getThemePreference() {
        return themePreference;
    }

    public void setThemePreference(String themePreference) {
        this.themePreference = themePreference;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public String getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(String updatedDate) {
        this.updatedDate = updatedDate;
    }

    public Boolean getEnableFilterEmail() {
        return enableFilterEmail;
    }

    public void setEnableFilterEmail(Boolean enableFilterEmail) {
        this.enableFilterEmail = enableFilterEmail;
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
