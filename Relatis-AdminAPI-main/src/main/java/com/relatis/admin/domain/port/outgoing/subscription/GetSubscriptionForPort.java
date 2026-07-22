package com.relatis.admin.domain.port.outgoing.subscription;

import java.util.List;

import com.relatis.admin.domain.model.SubscriptionFor;

public interface GetSubscriptionForPort {

	List<SubscriptionFor> getSubscriptionFor();
}
