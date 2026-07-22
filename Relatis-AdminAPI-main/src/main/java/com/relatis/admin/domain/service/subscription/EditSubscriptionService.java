package com.relatis.admin.domain.service.subscription;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.SubscriptionRequest;
import com.relatis.admin.domain.port.incoming.subscription.EditSubscription;
import com.relatis.admin.domain.port.outgoing.subscription.EditSubscriptionPort;

/**
 * This class is responsible for Modifying the existing "Subscriber" in the System.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */
@Service
public class EditSubscriptionService implements EditSubscription {

    private EditSubscriptionPort editSubscriptionPort;

    public EditSubscriptionService(EditSubscriptionPort editSubscriptionPort) {
        this.editSubscriptionPort = editSubscriptionPort;
    }

    @Override
    public SubscriptionRequest execute(SubscriptionRequest subscriptionRequest) {
    	System.out.println("At execute: "+subscriptionRequest.getSubscriptionFor());
        return editSubscriptionPort.editExistingSubscribersById(subscriptionRequest);
    }
}
