package com.relatis.admin.domain.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.CrmConfiguration;
import com.relatis.admin.infrastructure.database.entity.CrmConfigurationEntity;
import com.relatis.admin.infrastructure.database.repository.CrmConfigurationRepository;
import com.relatis.admin.infrastructure.util.CryptoService;

@Service
public class CrmConfigurationService {

    private final CrmConfigurationRepository crmConfigurationRepository;
    private final CryptoService cryptoService;

    public CrmConfigurationService(CrmConfigurationRepository crmConfigurationRepository, CryptoService cryptoService) {
        this.crmConfigurationRepository = crmConfigurationRepository;
        this.cryptoService = cryptoService;
    }

    public CrmConfiguration save(CrmConfiguration request) {
        Optional<CrmConfigurationEntity> existingOpt = crmConfigurationRepository.findFirstByOrgId(request.getOrgId());
        CrmConfigurationEntity entity = existingOpt.orElseGet(CrmConfigurationEntity::new);

        if (existingOpt.isEmpty()) {
            entity.setOrgId(request.getOrgId());
        }

        entity.setCrmType(request.getCrmType());
        entity.setName(request.getName());
        entity.setAuthType(request.getAuthType());
        entity.setBaseUrl(request.getBaseUrl());
        entity.setApiVersion(request.getApiVersion());
        entity.setApiKey(request.getApiKey());
        entity.setBranchId(request.getBranchId());
        entity.setEnabled(request.getEnabled());
        entity.setSyncDirection(request.getSyncDirection());
        entity.setSyncFrequencyMinutes(request.getSyncFrequencyMinutes());
        entity.setTokenUrl(request.getTokenUrl());
        entity.setTokenExpiresAt(request.getTokenExpiresAt());
        entity.setLastSyncTime(request.getLastSyncTime());
        entity.setUpdatedAt(java.time.LocalDateTime.now().toString());

        if (entity.getCreatedAt() == null) {
            entity.setCreatedAt(java.time.LocalDateTime.now().toString());
        }

        if (request.getClientId() != null) {
            entity.setClientId(cryptoService.encrypt(request.getClientId()));
        }
        if (request.getClientSecret() != null) {
            entity.setClientSecret(cryptoService.encrypt(request.getClientSecret()));
        }
        if (request.getAccessToken() != null) {
            entity.setAccessToken(cryptoService.encrypt(request.getAccessToken()));
        }
        if (request.getRefreshToken() != null) {
            entity.setRefreshToken(cryptoService.encrypt(request.getRefreshToken()));
        }

        CrmConfigurationEntity saved = crmConfigurationRepository.save(entity);
        return mapToModel(saved);
    }

    public Optional<CrmConfiguration> getByOrgId(Integer orgId) {
        return crmConfigurationRepository.findFirstByOrgId(orgId).map(this::mapToModel);
    }

    private CrmConfiguration mapToModel(CrmConfigurationEntity entity) {
        CrmConfiguration model = new CrmConfiguration();
        model.setId(entity.getId());
        model.setOrgId(entity.getOrgId());
        model.setCrmType(entity.getCrmType());
        model.setName(entity.getName());
        model.setAuthType(entity.getAuthType());
        model.setBaseUrl(entity.getBaseUrl());
        model.setApiVersion(entity.getApiVersion());
        model.setApiKey(entity.getApiKey());
        model.setBranchId(entity.getBranchId());
        model.setEnabled(entity.getEnabled());
        model.setSyncDirection(entity.getSyncDirection());
        model.setSyncFrequencyMinutes(entity.getSyncFrequencyMinutes());
        model.setTokenUrl(entity.getTokenUrl());
        model.setTokenExpiresAt(entity.getTokenExpiresAt());
        model.setLastSyncTime(entity.getLastSyncTime());
        model.setCreatedAt(entity.getCreatedAt());
        model.setUpdatedAt(entity.getUpdatedAt());
        model.setClientId(decryptIfPresent(entity.getClientId()));
        model.setClientSecret(decryptIfPresent(entity.getClientSecret()));
        model.setAccessToken(decryptIfPresent(entity.getAccessToken()));
        model.setRefreshToken(decryptIfPresent(entity.getRefreshToken()));
        return model;
    }

    private String decryptIfPresent(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return cryptoService.decrypt(value);
    }
}
