package com.relatis.admin.domain.port.incoming.subscription;

import java.util.List;

import com.relatis.admin.domain.model.SubscriptionRequest;

public interface GetAllSuspendedSubscribers {

	List<SubscriptionRequest> execute(String input);
}
