package com.relatis.admin.domain.port.outgoing.user;

import java.util.Optional;

import com.relatis.admin.infrastructure.database.entity.AppUserEntity;

public interface UpdateAppUserPort {

	Optional<AppUserEntity> updateAppUser(AppUserEntity appUser);
}
