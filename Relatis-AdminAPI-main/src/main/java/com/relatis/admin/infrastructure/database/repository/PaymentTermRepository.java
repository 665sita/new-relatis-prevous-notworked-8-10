package com.relatis.admin.infrastructure.database.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.relatis.admin.infrastructure.database.entity.PaymentTermEntity;

@Repository
public interface PaymentTermRepository extends CrudRepository<PaymentTermEntity, Integer>{

	
	List<PaymentTermEntity> findAll();

}
