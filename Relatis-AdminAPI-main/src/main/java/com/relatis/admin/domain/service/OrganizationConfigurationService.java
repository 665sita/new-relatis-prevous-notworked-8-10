package com.relatis.admin.domain.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.OrganizationConfiguration;
import com.relatis.admin.infrastructure.database.entity.OrganizationConfigurationEntity;
import com.relatis.admin.infrastructure.database.repository.OrganizationConfigurationRepository;

@Service
public class OrganizationConfigurationService {

    private final OrganizationConfigurationRepository organizationConfigurationRepository;

    public OrganizationConfigurationService(OrganizationConfigurationRepository organizationConfigurationRepository) {
        this.organizationConfigurationRepository = organizationConfigurationRepository;
    }

    public OrganizationConfiguration save(OrganizationConfiguration request) {
        Optional<OrganizationConfigurationEntity> existingOpt = organizationConfigurationRepository.findFirstByOrgId(request.getOrgId());
        OrganizationConfigurationEntity entity = existingOpt.orElseGet(OrganizationConfigurationEntity::new);

        if (existingOpt.isEmpty()) {
            entity.setOrgId(request.getOrgId());
        }

        entity.setMaxPageSize(request.getMaxPageSize());
        entity.setMessagePollingFrequency(request.getMessagePollingFrequency());
        entity.setDateFormat(request.getDateFormat());
        entity.setDefaultCasePriority(request.getDefaultCasePriority());
        entity.setDefaultCaseType(request.getDefaultCaseType());
        entity.setMessageActionTimeLimit(request.getMessageActionTimeLimit());
        entity.setMessageSlaAlertThreshold(request.getMessageSlaAlertThreshold());
        entity.setCaseClosureTimeLimit(request.getCaseClosureTimeLimit());
        entity.setCaseSlaAlertThreshold(request.getCaseSlaAlertThreshold());
        entity.setEnableNotifications(request.getEnableNotifications());
        entity.setEnableEmailNotifications(request.getEnableEmailNotifications());
        entity.setMessageAutoReply(request.getMessageAutoReply());
        entity.setAllowCaseEventTrigger(request.getAllowCaseEventTrigger());
        entity.setAutoReplyType(request.getAutoReplyType());
        entity.setAllowDataExport(request.getAllowDataExport());
        entity.setAiSentimentAnalysis(request.getAiSentimentAnalysis());
        entity.setAiSeverityAnalysis(request.getAiSeverityAnalysis());
        entity.setAiAudioTranscription(request.getAiAudioTranscription());
        entity.setOrganizationLogoUrl(request.getOrganizationLogoUrl());
        entity.setAddCaseDetailToAILearning(request.getAddCaseDetailToAILearning());
        entity.setAiUpdateForMessageSeverity(request.getAiUpdateForMessageSeverity());
        entity.setAiUpdateForSentiment(request.getAiUpdateForSentiment());
        entity.setAiUpdateForSeverity(request.getAiUpdateForSeverity());
        entity.setAllowAiAudioTranscribe(request.getAllowAiAudioTranscribe());
        entity.setAllowCaseEvent(request.getAllowCaseEvent());
        entity.setAllowUpdateCustomer(request.getAllowUpdateCustomer());
        entity.setBaseCaseAlertTime(request.getBaseCaseAlertTime());
        entity.setBaseCaseClosureTimeLimit(request.getBaseCaseClosureTimeLimit());
        entity.setBaseMessageActionTimeLimit(request.getBaseMessageActionTimeLimit());
        entity.setBaseMessageAlertTime(request.getBaseMessageAlertTime());
        entity.setBranchId(request.getBranchId());
        entity.setDefaultLanguage(request.getDefaultLanguage());
        entity.setEnableReplyFollowup(request.getEnableReplyFollowup());
        entity.setFeedbackMode(request.getFeedbackMode());
        entity.setMaxCaseWorkSpace(request.getMaxCaseWorkSpace());
        entity.setMaxSpamIdentificationValue(request.getMaxSpamIdentificationValue());
        entity.setMinSpamIdentificationValue(request.getMinSpamIdentificationValue());
        entity.setRaiCriticalityThreshold(request.getRaiCriticalityThreshold());
        entity.setThemePreference(request.getThemePreference());
        entity.setUpdatedBy(request.getUpdatedBy());
        entity.setUpdatedDate(request.getUpdatedDate());
        entity.setEnableFilterEmail(request.getEnableFilterEmail());
        entity.setUpdatedAt(java.time.LocalDateTime.now().toString());

        if (entity.getCreatedAt() == null) {
            entity.setCreatedAt(java.time.LocalDateTime.now().toString());
        }

        OrganizationConfigurationEntity saved = organizationConfigurationRepository.save(entity);
        return mapToModel(saved);
    }

    public OrganizationConfiguration update(OrganizationConfiguration request) {
        if (request == null || request.getOrgId() == null) {
            throw new IllegalArgumentException("Organization ID is required.");
        }

        Optional<OrganizationConfigurationEntity> existingOpt = organizationConfigurationRepository.findFirstByOrgId(request.getOrgId());
        OrganizationConfigurationEntity entity = existingOpt.orElseThrow(
                () -> new IllegalArgumentException("Organization configuration not found for orgId: " + request.getOrgId()));

        entity.setMaxPageSize(request.getMaxPageSize());
        entity.setMessagePollingFrequency(request.getMessagePollingFrequency());
        entity.setDateFormat(request.getDateFormat());
        entity.setDefaultCasePriority(request.getDefaultCasePriority());
        entity.setDefaultCaseType(request.getDefaultCaseType());
        entity.setMessageActionTimeLimit(request.getMessageActionTimeLimit());
        entity.setMessageSlaAlertThreshold(request.getMessageSlaAlertThreshold());
        entity.setCaseClosureTimeLimit(request.getCaseClosureTimeLimit());
        entity.setCaseSlaAlertThreshold(request.getCaseSlaAlertThreshold());
        entity.setEnableNotifications(request.getEnableNotifications());
        entity.setEnableEmailNotifications(request.getEnableEmailNotifications());
        entity.setMessageAutoReply(request.getMessageAutoReply());
        entity.setAllowCaseEventTrigger(request.getAllowCaseEventTrigger());
        entity.setAutoReplyType(request.getAutoReplyType());
        entity.setAllowDataExport(request.getAllowDataExport());
        entity.setAiSentimentAnalysis(request.getAiSentimentAnalysis());
        entity.setAiSeverityAnalysis(request.getAiSeverityAnalysis());
        entity.setAiAudioTranscription(request.getAiAudioTranscription());
        entity.setOrganizationLogoUrl(request.getOrganizationLogoUrl());
        entity.setAddCaseDetailToAILearning(request.getAddCaseDetailToAILearning());
        entity.setAiUpdateForMessageSeverity(request.getAiUpdateForMessageSeverity());
        entity.setAiUpdateForSentiment(request.getAiUpdateForSentiment());
        entity.setAiUpdateForSeverity(request.getAiUpdateForSeverity());
        entity.setAllowAiAudioTranscribe(request.getAllowAiAudioTranscribe());
        entity.setAllowCaseEvent(request.getAllowCaseEvent());
        entity.setAllowUpdateCustomer(request.getAllowUpdateCustomer());
        entity.setBaseCaseAlertTime(request.getBaseCaseAlertTime());
        entity.setBaseCaseClosureTimeLimit(request.getBaseCaseClosureTimeLimit());
        entity.setBaseMessageActionTimeLimit(request.getBaseMessageActionTimeLimit());
        entity.setBaseMessageAlertTime(request.getBaseMessageAlertTime());
        entity.setBranchId(request.getBranchId());
        entity.setDefaultLanguage(request.getDefaultLanguage());
        entity.setEnableReplyFollowup(request.getEnableReplyFollowup());
        entity.setFeedbackMode(request.getFeedbackMode());
        entity.setMaxCaseWorkSpace(request.getMaxCaseWorkSpace());
        entity.setMaxSpamIdentificationValue(request.getMaxSpamIdentificationValue());
        entity.setMinSpamIdentificationValue(request.getMinSpamIdentificationValue());
        entity.setRaiCriticalityThreshold(request.getRaiCriticalityThreshold());
        entity.setThemePreference(request.getThemePreference());
        entity.setUpdatedBy(request.getUpdatedBy());
        entity.setUpdatedDate(request.getUpdatedDate());
        entity.setEnableFilterEmail(request.getEnableFilterEmail());
        entity.setUpdatedAt(java.time.LocalDateTime.now().toString());

        OrganizationConfigurationEntity saved = organizationConfigurationRepository.save(entity);
        return mapToModel(saved);
    }

    public OrganizationConfiguration saveLogoForOrg(Integer orgId, String logoUrl) {
        if (orgId == null) {
            throw new IllegalArgumentException("Organization ID is required.");
        }
        if (logoUrl == null || logoUrl.isBlank()) {
            throw new IllegalArgumentException("Logo URL is required.");
        }

        Optional<OrganizationConfigurationEntity> existingOpt = organizationConfigurationRepository.findFirstByOrgId(orgId);
        OrganizationConfigurationEntity entity = existingOpt.orElseGet(OrganizationConfigurationEntity::new);

        if (existingOpt.isEmpty()) {
            entity.setOrgId(orgId);
        }

        entity.setOrganizationLogoUrl(logoUrl);
        entity.setUpdatedAt(java.time.LocalDateTime.now().toString());

        if (entity.getCreatedAt() == null) {
            entity.setCreatedAt(java.time.LocalDateTime.now().toString());
        }

        OrganizationConfigurationEntity saved = organizationConfigurationRepository.save(entity);
        return mapToModel(saved);
    }

    public Optional<OrganizationConfiguration> getByOrgId(Integer orgId) {
        return organizationConfigurationRepository.findFirstByOrgId(orgId).map(this::mapToModel);
    }

    private OrganizationConfiguration mapToModel(OrganizationConfigurationEntity entity) {
        OrganizationConfiguration model = new OrganizationConfiguration();
        model.setId(entity.getId());
        model.setOrgId(entity.getOrgId());
        model.setMaxPageSize(entity.getMaxPageSize());
        model.setMessagePollingFrequency(entity.getMessagePollingFrequency());
        model.setDateFormat(entity.getDateFormat());
        model.setDefaultCasePriority(entity.getDefaultCasePriority());
        model.setDefaultCaseType(entity.getDefaultCaseType());
        model.setMessageActionTimeLimit(entity.getMessageActionTimeLimit());
        model.setMessageSlaAlertThreshold(entity.getMessageSlaAlertThreshold());
        model.setCaseClosureTimeLimit(entity.getCaseClosureTimeLimit());
        model.setCaseSlaAlertThreshold(entity.getCaseSlaAlertThreshold());
        model.setEnableNotifications(entity.getEnableNotifications());
        model.setEnableEmailNotifications(entity.getEnableEmailNotifications());
        model.setMessageAutoReply(entity.getMessageAutoReply());
        model.setAllowCaseEventTrigger(entity.getAllowCaseEventTrigger());
        model.setAutoReplyType(entity.getAutoReplyType());
        model.setAllowDataExport(entity.getAllowDataExport());
        model.setAiSentimentAnalysis(entity.getAiSentimentAnalysis());
        model.setAiSeverityAnalysis(entity.getAiSeverityAnalysis());
        model.setAiAudioTranscription(entity.getAiAudioTranscription());
        model.setOrganizationLogoUrl(entity.getOrganizationLogoUrl());
        model.setAddCaseDetailToAILearning(entity.getAddCaseDetailToAILearning());
        model.setAiUpdateForMessageSeverity(entity.getAiUpdateForMessageSeverity());
        model.setAiUpdateForSentiment(entity.getAiUpdateForSentiment());
        model.setAiUpdateForSeverity(entity.getAiUpdateForSeverity());
        model.setAllowAiAudioTranscribe(entity.getAllowAiAudioTranscribe());
        model.setAllowCaseEvent(entity.getAllowCaseEvent());
        model.setAllowUpdateCustomer(entity.getAllowUpdateCustomer());
        model.setBaseCaseAlertTime(entity.getBaseCaseAlertTime());
        model.setBaseCaseClosureTimeLimit(entity.getBaseCaseClosureTimeLimit());
        model.setBaseMessageActionTimeLimit(entity.getBaseMessageActionTimeLimit());
        model.setBaseMessageAlertTime(entity.getBaseMessageAlertTime());
        model.setBranchId(entity.getBranchId());
        model.setDefaultLanguage(entity.getDefaultLanguage());
        model.setEnableReplyFollowup(entity.getEnableReplyFollowup());
        model.setFeedbackMode(entity.getFeedbackMode());
        model.setMaxCaseWorkSpace(entity.getMaxCaseWorkSpace());
        model.setMaxSpamIdentificationValue(entity.getMaxSpamIdentificationValue());
        model.setMinSpamIdentificationValue(entity.getMinSpamIdentificationValue());
        model.setRaiCriticalityThreshold(entity.getRaiCriticalityThreshold());
        model.setThemePreference(entity.getThemePreference());
        model.setUpdatedBy(entity.getUpdatedBy());
        model.setUpdatedDate(entity.getUpdatedDate());
        model.setEnableFilterEmail(entity.getEnableFilterEmail());
        model.setCreatedAt(entity.getCreatedAt());
        model.setUpdatedAt(entity.getUpdatedAt());
        return model;
    }
}
