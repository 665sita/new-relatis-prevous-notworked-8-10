package com.relatis.admin.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.relatis.admin.domain.model.CrmConfiguration;
import com.relatis.admin.infrastructure.database.entity.CrmConfigurationEntity;
import com.relatis.admin.infrastructure.database.repository.CrmConfigurationRepository;
import com.relatis.admin.infrastructure.util.CryptoService;

@ExtendWith(MockitoExtension.class)
class CrmConfigurationServiceTest {

    @Mock
    private CrmConfigurationRepository crmConfigurationRepository;

    @Mock
    private CryptoService cryptoService;

    @InjectMocks
    private CrmConfigurationService crmConfigurationService;

    @Test
    void save_shouldUpdateExistingConfigurationForSameOrg_whenCreatingNewRecord() {
        CrmConfigurationEntity existingEntity = new CrmConfigurationEntity();
        existingEntity.setId(77L);
        existingEntity.setOrgId(1);
        existingEntity.setCrmType("ZOHO");
        existingEntity.setName("Old CRM");

        when(crmConfigurationRepository.findFirstByOrgId(1)).thenReturn(Optional.of(existingEntity));
        when(crmConfigurationRepository.save(any(CrmConfigurationEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(cryptoService.encrypt("client-id")).thenReturn("client-id");
        when(cryptoService.encrypt("secret")).thenReturn("secret");

        CrmConfiguration input = new CrmConfiguration();
        input.setOrgId(1);
        input.setCrmType("ZOHO");
        input.setName("Zoho CRM Production");
        input.setClientId("client-id");
        input.setClientSecret("secret");

        crmConfigurationService.save(input);

        ArgumentCaptor<CrmConfigurationEntity> captor = ArgumentCaptor.forClass(CrmConfigurationEntity.class);
        verify(crmConfigurationRepository).save(captor.capture());

        CrmConfigurationEntity savedEntity = captor.getValue();
        assertEquals(77L, savedEntity.getId());
        assertEquals("Zoho CRM Production", savedEntity.getName());
        assertEquals("client-id", savedEntity.getClientId());
        assertEquals(1, savedEntity.getOrgId());
    }
}
