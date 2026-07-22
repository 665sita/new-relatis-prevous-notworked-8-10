package com.relatis.admin.domain.port.outgoing.subscription;

import com.relatis.admin.domain.model.SubscriptionRequest;

public interface GetSubscriberByIdPort {

    SubscriptionRequest getSubscriberById(Long id);
}
