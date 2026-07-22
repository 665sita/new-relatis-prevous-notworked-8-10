package com.relatis.admin.domain.service.subscription;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.SubscriptionRequest;
import com.relatis.admin.domain.port.incoming.subscription.GetSubscriberById;
import com.relatis.admin.domain.port.outgoing.subscription.GetSubscriberByIdPort;

/**
 * This class is responsible for Get all the "Subscribers" in the System.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */
@Service
public class GetSubscriberByIdService implements GetSubscriberById {

    private GetSubscriberByIdPort getSubscriberByIdPort;

    public GetSubscriberByIdService(GetSubscriberByIdPort getSubscriberByIdPort) {
        this.getSubscriberByIdPort = getSubscriberByIdPort;
    }

    @Override
    public SubscriptionRequest execute(Long id) {

        return getSubscriberByIdPort.getSubscriberById(id);
    }
}
