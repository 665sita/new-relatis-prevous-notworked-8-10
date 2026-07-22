package com.relatis.admin.infrastructure.database.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.relatis.admin.infrastructure.database.entity.SubscriptionRequestEntity;

@Repository
public interface SubscriptionRepository extends CrudRepository<SubscriptionRequestEntity, Integer> {
	
    List<SubscriptionRequestEntity> findAll();
    
    Optional<SubscriptionRequestEntity> findById(Long id);

    @Query("from SubscriptionRequestEntity a where a.organizationName=:organizationName and a.orgType =:orgType ")
	Optional<SubscriptionRequestEntity> findByNameAndType(String organizationName, Integer orgType);
    
    @Query("from SubscriptionRequestEntity a where a.organizationName LIKE :organizationName%")
    List<SubscriptionRequestEntity> findByOrganizationName(@Param("organizationName") String organizationName);

    @Query("from SubscriptionRequestEntity a where a.email LIKE :email%")
    List<SubscriptionRequestEntity> findByEmail(@Param("email") String email);
    
    @Query("from SubscriptionRequestEntity a where a.activationstatus = :activationstatus and a.organizationName LIKE :input%")
    List<SubscriptionRequestEntity> findAllSubscribersByOrg(@Param("activationstatus") int activationstatus, @Param("input") String input);
    
    @Query("from SubscriptionRequestEntity a where a.activationstatus = :activationstatus and a.email LIKE :input%")
    List<SubscriptionRequestEntity> findAllSubscribersByEmail(@Param("activationstatus") int activationstatus, @Param("input") String input);
    
}
