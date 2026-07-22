package com.relatis.admin.domain.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.AzureGraphCredential;
import com.relatis.admin.infrastructure.database.entity.AzureGraphCredentialEntity;
import com.relatis.admin.infrastructure.database.repository.AzureGraphCredentialRepository;
import com.relatis.admin.infrastructure.util.CryptoService;

@Service
public class AzureGraphCredentialService {

    private final AzureGraphCredentialRepository azureGraphCredentialRepository;
    private final CryptoService cryptoService;

    public AzureGraphCredentialService(AzureGraphCredentialRepository azureGraphCredentialRepository,
                                       CryptoService cryptoService) {
        this.azureGraphCredentialRepository = azureGraphCredentialRepository;
        this.cryptoService = cryptoService;
    }

    public List<AzureGraphCredential> findAll() {
        return azureGraphCredentialRepository.findAll().stream()
                .map(this::toModel)
                .collect(Collectors.toList());
    }

    public Optional<AzureGraphCredential> findById(Long id) {
        return azureGraphCredentialRepository.findById(id).map(this::toModel);
    }

    public List<AzureGraphCredential> findByOrgId(Integer orgId) {
        if (orgId == null) {
            return findAll();
        }
        return azureGraphCredentialRepository.findByOrgId(orgId).stream()
                .map(this::toModel)
                .collect(Collectors.toList());
    }

    public AzureGraphCredential save(AzureGraphCredential credential) {
        if (credential == null) {
            throw new IllegalArgumentException("Credential cannot be null");
        }

        AzureGraphCredentialEntity entity;
        if (credential.getId() != null) {
            AzureGraphCredentialEntity existing = azureGraphCredentialRepository.findById(credential.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Azure Graph credential not found for id: " + credential.getId()));
            BeanUtils.copyProperties(credential, existing, "id");
            entity = existing;
        } else {
            entity = toEntity(credential);
        }

        if (entity.getOrgId() == null) {
            entity.setOrgId(1);
        }

        if (entity.getRefreshToken() != null && !entity.getRefreshToken().isEmpty()) {
            entity.setRefreshToken(cryptoService.encrypt(entity.getRefreshToken()));
        }

        AzureGraphCredentialEntity saved = azureGraphCredentialRepository.save(entity);
        return toModel(saved);
    }

    private AzureGraphCredentialEntity toEntity(AzureGraphCredential credential) {
        AzureGraphCredentialEntity entity = new AzureGraphCredentialEntity();
        BeanUtils.copyProperties(credential, entity);
        return entity;
    }

    private AzureGraphCredential toModel(AzureGraphCredentialEntity entity) {
        AzureGraphCredential credential = new AzureGraphCredential();
        BeanUtils.copyProperties(entity, credential);
        if (credential.getRefreshToken() != null && !credential.getRefreshToken().isEmpty()) {
            credential.setRefreshToken(cryptoService.decrypt(credential.getRefreshToken()));
        }
        return credential;
    }
}
