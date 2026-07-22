package com.relatis.admin.infrastructure.database.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.relatis.admin.infrastructure.database.entity.WhatsappConfigurationEntity;

public interface WhatsappConfigurationRepository extends JpaRepository<WhatsappConfigurationEntity, Long> {

    Optional<WhatsappConfigurationEntity> findFirstByOrgId(Integer orgId);
}
