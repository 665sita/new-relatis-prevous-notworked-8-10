package com.relatis.admin.domain.port.incoming.subscription;

import com.relatis.admin.domain.model.SubscriptionRequest;

public interface UpdateSubscriptionStatus {

    SubscriptionRequest execute(SubscriptionRequest subscriptionRequest);

}
