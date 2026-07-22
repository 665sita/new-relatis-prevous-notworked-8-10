package com.relatis.admin.domain.model;

public class OrganizationConfiguration {

    private Long id;
    private Integer orgId;
    private Integer maxPageSize;
    private Integer messagePollingFrequency;
    private String dateFormat;
    private String defaultCasePriority;
    private String defaultCaseType;
    private String messageActionTimeLimit;
    private String messageSlaAlertThreshold;
    private String caseClosureTimeLimit;
    private String caseSlaAlertThreshold;
    private Boolean enableNotifications;
    private Boolean enableEmailNotifications;
    private Boolean messageAutoReply;
    private Boolean allowCaseEventTrigger;
    private String autoReplyType;
    private Boolean allowDataExport;
    private Boolean aiSentimentAnalysis;
    private Boolean aiSeverityAnalysis;
    private Boolean aiAudioTranscription;
    private String organizationLogoUrl;
    private String createdAt;
    private String updatedAt;
    private Boolean addCaseDetailToAILearning;
    private Boolean aiUpdateForMessageSeverity;
    private Boolean aiUpdateForSentiment;
    private Boolean aiUpdateForSeverity;
    private Boolean allowAiAudioTranscribe;
    private Boolean allowCaseEvent;
    private Boolean allowUpdateCustomer;
    private Integer baseCaseAlertTime;
    private Integer baseCaseClosureTimeLimit;
    private Integer baseMessageActionTimeLimit;
    private Integer baseMessageAlertTime;
    private Integer branchId;
    private String defaultLanguage;
    private Boolean enableReplyFollowup;
    private Integer feedbackMode;
    private Integer maxCaseWorkSpace;
    private Integer maxSpamIdentificationValue;
    private Integer minSpamIdentificationValue;
    private Integer raiCriticalityThreshold;
    private String themePreference;
    private String updatedBy;
    private String updatedDate;
    private Boolean enableFilterEmail;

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
}
