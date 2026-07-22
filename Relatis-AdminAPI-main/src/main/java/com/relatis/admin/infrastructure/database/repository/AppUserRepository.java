package com.relatis.admin.infrastructure.database.repository;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.relatis.admin.domain.model.UserStatusDTO;
import com.relatis.admin.infrastructure.database.entity.AppUserEntity;

@Repository
public interface AppUserRepository extends CrudRepository<AppUserEntity, Integer> {
    
	Optional<AppUserEntity> findById(Long id);
    
    Optional<AppUserEntity> findByLoginName(String loginName);
    
//    @Query("from AppUserEntity a where a.loginName=:loginName and a.sourceApp=:sourceApp")
//    Optional<AppUserEntity> findByLoginNameAndSourceApp(@Param("loginName") String loginName, @Param("sourceApp") String sourceApp);
    @Query("from AppUserEntity a where a.loginName=:loginName and a.isActive=:isActive")
    Optional<AppUserEntity> findByLoginNameAndIsActive(@Param("loginName") String loginName, @Param("isActive") Boolean isActive);
    
    @Query("from AppUserEntity a where a.loginName=:loginName and a.passcode =:passcode and a.isActive=true and a.sourceApp=:sourceApp")
    Optional<AppUserEntity> findByLoginAndPasscode(@Param("loginName") String loginName, @Param("passcode") String passcode, @Param("sourceApp") String sourceApp);

    @Query("from AppUserEntity a where a.loginName=:loginName and a.otp =:otp and a.isActive=true and a.otpExpiryDatetime > :timestamp")
	List<AppUserEntity> findByLoginNameAndOtp(@Param("loginName") String loginName, @Param("otp") String otp,  @Param("timestamp") Timestamp timestamp);
    
    //Optional<AppUserEntity> findByEmail(String email);
    
    @Query("from AppUserEntity a where a.otp =:otp and a.isActive=true and a.otpExpiryDatetime > :timestamp")
    List<AppUserEntity> findByOtp(@Param("otp") String otp, @Param("timestamp") Timestamp timestamp);
    
    @Query("Select a.sourceApp from AppUserEntity a where a.loginName=:loginName and a.passcode =:passcode")
    String findByUserNameAndPassword(@Param("loginName") String loginName, @Param("passcode") String passcode);

	@Query("SELECT new com.relatis.admin.domain.model.UserStatusDTO("
			+ "(SELECT COUNT(u1.id) FROM AppUserEntity u1 WHERE u1.orgId=:orgId AND u1.isActive = true), " +

			"(SELECT COUNT(u2.id) FROM AppUserEntity u2 WHERE  u2.orgId=:orgId AND u2.isActive = true AND EXISTS ("
			+ "   SELECT 1 FROM LoginHistory lh " + "   WHERE lh.appUserId = u2.id " + "   AND lh.loginTime = ("
			+ "       SELECT MAX(lh2.loginTime) FROM LoginHistory lh2 WHERE lh2.appUserId = u2.id" + "   ) "
			+ "   AND MONTH(lh.loginTime) = MONTH(CURRENT_DATE) " + "   AND YEAR(lh.loginTime) = YEAR(CURRENT_DATE)"
			+ ")), " +

			"(SELECT COUNT(u3.id) FROM AppUserEntity u3 WHERE u3.orgId=:orgId AND  u3.isActive = false "
			+ "   AND MONTH(u3.updatedDate) = MONTH(CURRENT_DATE) "
			+ "   AND YEAR(u3.updatedDate) = YEAR(CURRENT_DATE))" +

			") FROM LoginHistory lh WHERE lh.id = 1")
	UserStatusDTO getOrgStats(@Param("orgId") Integer orgId);
}
