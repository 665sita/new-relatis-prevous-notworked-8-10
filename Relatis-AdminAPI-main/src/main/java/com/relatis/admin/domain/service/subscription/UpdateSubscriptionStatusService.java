package com.relatis.admin.domain.service.subscription;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.SubscriptionRequest;
import com.relatis.admin.domain.port.incoming.subscription.UpdateSubscriptionStatus;
import com.relatis.admin.domain.port.outgoing.subscription.UpdateSubscriptionPort;

/**
 * This class is responsible for user subscription status in the System.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */
@Service
public class UpdateSubscriptionStatusService implements UpdateSubscriptionStatus {

    private UpdateSubscriptionPort updateSubscriptionPort;

    public UpdateSubscriptionStatusService(UpdateSubscriptionPort updateSubscriptionPort) {
        this.updateSubscriptionPort = updateSubscriptionPort;
    }

    public SubscriptionRequest execute(SubscriptionRequest subscriptionRequest) {
        return updateSubscriptionPort.updateSubscriptionStatusById(subscriptionRequest);
    }
}
