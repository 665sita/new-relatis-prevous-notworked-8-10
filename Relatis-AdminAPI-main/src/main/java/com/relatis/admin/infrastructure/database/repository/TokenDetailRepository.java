package com.relatis.admin.infrastructure.database.repository;

import java.sql.Timestamp;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.relatis.admin.infrastructure.database.entity.TokenDetails;

@Repository
public interface TokenDetailRepository extends CrudRepository<TokenDetails, Integer> {
    
    @Query("from TokenDetails where expiryDateTime>=:currentDate and expiryStatus=false and token=:token ")
    TokenDetails validateToken(@Param("token") String token, @Param("currentDate") Timestamp zdt);
    
}
