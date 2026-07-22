package com.relatis.admin.infrastructure.database.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.relatis.admin.infrastructure.database.entity.PurchaseTokenDetailEntity;

@Repository
public interface PurchaseTokenDetailsRepository extends CrudRepository<PurchaseTokenDetailEntity, Integer>{

	
	List<PurchaseTokenDetailEntity> findAll();

}
