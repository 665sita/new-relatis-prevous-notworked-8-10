package com.relatis.admin.infrastructure.database.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.relatis.admin.infrastructure.database.entity.AzureGraphCredentialEntity;

@Repository
public interface AzureGraphCredentialRepository extends CrudRepository<AzureGraphCredentialEntity, Long> {
    List<AzureGraphCredentialEntity> findAll();
    List<AzureGraphCredentialEntity> findByOrgId(Integer orgId);
}
