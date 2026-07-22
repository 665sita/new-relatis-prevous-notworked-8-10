package com.relatis.admin.domain.service.subscription;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.SubscriptionRequest;
import com.relatis.admin.domain.port.incoming.subscription.AddNewSubscription;
import com.relatis.admin.domain.port.outgoing.subscription.AddNewSubscriptionPort;

/**
 * This class is responsible for Adding the new "Subscriber" to the System.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */
@Service
public class AddNewSubscriptionService implements AddNewSubscription {

    private AddNewSubscriptionPort addNewSubscriptionPort;

    public AddNewSubscriptionService(AddNewSubscriptionPort addNewSubscriptionPort) {
        this.addNewSubscriptionPort = addNewSubscriptionPort;
    }

    public SubscriptionRequest execute(SubscriptionRequest subscriptionRequest) {

        return addNewSubscriptionPort.addNewSubscriber(subscriptionRequest);
    }
}
