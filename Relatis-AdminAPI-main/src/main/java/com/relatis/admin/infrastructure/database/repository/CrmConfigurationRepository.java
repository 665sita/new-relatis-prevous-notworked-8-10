package com.relatis.admin.infrastructure.database.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.relatis.admin.infrastructure.database.entity.CrmConfigurationEntity;

@Repository
public interface CrmConfigurationRepository extends JpaRepository<CrmConfigurationEntity, Long> {
    Optional<CrmConfigurationEntity> findFirstByOrgId(Integer orgId);
}
