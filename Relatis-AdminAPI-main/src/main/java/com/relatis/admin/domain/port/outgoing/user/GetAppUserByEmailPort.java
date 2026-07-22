package com.relatis.admin.domain.port.outgoing.user;

import com.relatis.admin.infrastructure.database.entity.AppUserEntity;

public interface GetAppUserByEmailPort {

    //AppUserEntity getAppUserByEmail(String email, String sourceApp);
    AppUserEntity getAppUserByEmail(String email, Boolean isActive);
    
}
