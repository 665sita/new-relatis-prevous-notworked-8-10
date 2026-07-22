package com.relatis.admin.domain.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.WhatsappConfiguration;
import com.relatis.admin.infrastructure.database.entity.WhatsappConfigurationEntity;
import com.relatis.admin.infrastructure.database.repository.WhatsappConfigurationRepository;
import com.relatis.admin.infrastructure.util.CryptoService;

@Service
public class WhatsappConfigurationService {

    private final WhatsappConfigurationRepository whatsappConfigurationRepository;
    private final CryptoService cryptoService;

    public WhatsappConfigurationService(WhatsappConfigurationRepository whatsappConfigurationRepository, CryptoService cryptoService) {
        this.whatsappConfigurationRepository = whatsappConfigurationRepository;
        this.cryptoService = cryptoService;
    }

    public WhatsappConfiguration save(WhatsappConfiguration request) {
        Optional<WhatsappConfigurationEntity> existingOpt = whatsappConfigurationRepository.findFirstByOrgId(request.getOrgId());
        WhatsappConfigurationEntity entity = existingOpt.orElseGet(WhatsappConfigurationEntity::new);

        if (existingOpt.isEmpty()) {
            entity.setOrgId(request.getOrgId());
        }

        if (request.getWhatsappAccessToken() != null) {
            entity.setWhatsappAccessToken(cryptoService.encrypt(request.getWhatsappAccessToken()));
        }
        if (request.getWhatsappPhoneNumberId() != null) {
            entity.setWhatsappPhoneNumberId(request.getWhatsappPhoneNumberId());
        }
        if (request.getWhatsappApiVersion() != null) {
            entity.setWhatsappApiVersion(request.getWhatsappApiVersion());
        }
        if (request.getWhatsappVerifyToken() != null) {
            entity.setWhatsappVerifyToken(cryptoService.encrypt(request.getWhatsappVerifyToken()));
        }
        if (request.getWhatsappAppSecret() != null) {
            entity.setWhatsappAppSecret(cryptoService.encrypt(request.getWhatsappAppSecret()));
        }
        entity.setUpdatedAt(java.time.LocalDateTime.now().toString());

        if (entity.getCreatedAt() == null) {
            entity.setCreatedAt(java.time.LocalDateTime.now().toString());
        }

        WhatsappConfigurationEntity saved = whatsappConfigurationRepository.save(entity);
        return mapToModel(saved);
    }

    public Optional<WhatsappConfiguration> getByOrgId(Integer orgId) {
        return whatsappConfigurationRepository.findFirstByOrgId(orgId).map(this::mapToModel);
    }

    private WhatsappConfiguration mapToModel(WhatsappConfigurationEntity entity) {
        WhatsappConfiguration model = new WhatsappConfiguration();
        model.setId(entity.getId());
        model.setOrgId(entity.getOrgId());
        model.setWhatsappAccessToken(decryptIfPresent(entity.getWhatsappAccessToken()));
        model.setWhatsappPhoneNumberId(entity.getWhatsappPhoneNumberId());
        model.setWhatsappApiVersion(entity.getWhatsappApiVersion());
        model.setWhatsappVerifyToken(decryptIfPresent(entity.getWhatsappVerifyToken()));
        model.setWhatsappAppSecret(decryptIfPresent(entity.getWhatsappAppSecret()));
        model.setCreatedAt(entity.getCreatedAt());
        model.setUpdatedAt(entity.getUpdatedAt());
        return model;
    }

    private String decryptIfPresent(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return cryptoService.decrypt(value);
    }
}
