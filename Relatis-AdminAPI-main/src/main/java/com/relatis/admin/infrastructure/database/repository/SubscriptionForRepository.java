package com.relatis.admin.infrastructure.database.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.relatis.admin.infrastructure.database.entity.SubscriptionForEntity;

@Repository
public interface SubscriptionForRepository extends CrudRepository<SubscriptionForEntity, Integer>{

	List<SubscriptionForEntity> findAll();

	@Query("SELECT a.clientUrl FROM SubscriptionForEntity a WHERE a.id=:id")
	String findUrlById(@Param("id") Integer id);
	
	@Query("SELECT a.sourceApp FROM SubscriptionForEntity a WHERE a.id=:id")
	String findSourceAppById(@Param("id") Integer id);
	
}
