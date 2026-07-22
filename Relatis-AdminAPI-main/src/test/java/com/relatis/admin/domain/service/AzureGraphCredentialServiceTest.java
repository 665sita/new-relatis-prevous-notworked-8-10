package com.relatis.admin.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.relatis.admin.domain.model.AzureGraphCredential;
import com.relatis.admin.infrastructure.database.entity.AzureGraphCredentialEntity;
import com.relatis.admin.infrastructure.database.repository.AzureGraphCredentialRepository;
import com.relatis.admin.infrastructure.util.CryptoService;

@ExtendWith(MockitoExtension.class)
class AzureGraphCredentialServiceTest {

    @Mock
    private AzureGraphCredentialRepository azureGraphCredentialRepository;

    @Mock
    private CryptoService cryptoService;

    @InjectMocks
    private AzureGraphCredentialService azureGraphCredentialService;

    @Test
    void findAllShouldReturnMappedCredentialsFromRepository() {
        AzureGraphCredentialEntity entity = new AzureGraphCredentialEntity();
        entity.setId(1L);
        entity.setTenantId("tenant-1");
        entity.setOrgId(1);
        entity.setRefreshToken("secret-token");

        when(azureGraphCredentialRepository.findAll()).thenReturn(List.of(entity));
        when(cryptoService.decrypt("secret-token")).thenReturn("secret-token");

        List<AzureGraphCredential> credentials = azureGraphCredentialService.findAll();

        assertEquals(1, credentials.size());
        assertEquals("tenant-1", credentials.get(0).getTenantId());
        assertEquals("secret-token", credentials.get(0).getRefreshToken());
    }
}
