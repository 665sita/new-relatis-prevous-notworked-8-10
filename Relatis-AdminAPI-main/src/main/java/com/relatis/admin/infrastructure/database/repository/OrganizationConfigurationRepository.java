package com.relatis.admin.infrastructure.database.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.relatis.admin.infrastructure.database.entity.OrganizationConfigurationEntity;

public interface OrganizationConfigurationRepository extends JpaRepository<OrganizationConfigurationEntity, Long> {

    Optional<OrganizationConfigurationEntity> findFirstByOrgId(Integer orgId);
}
