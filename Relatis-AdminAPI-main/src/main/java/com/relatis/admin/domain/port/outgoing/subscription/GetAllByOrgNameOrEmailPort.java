package com.relatis.admin.domain.port.outgoing.subscription;

import java.util.List;

import com.relatis.admin.domain.model.SubscriptionRequest;

public interface GetAllByOrgNameOrEmailPort {

	List<SubscriptionRequest> getAllByOrgNameOrEmail(String input);
}
