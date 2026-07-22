package com.relatis.admin.domain.service.subscription;

import java.util.List;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.SubscriptionRequest;
import com.relatis.admin.domain.port.incoming.subscription.GetAllSubscribers;
import com.relatis.admin.domain.port.outgoing.subscription.GetAllSubscribersPort;

/**
 * This class is responsible for Get all the "Subscribers" in the System.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */
@Service
public class GetAllSubscribersService implements GetAllSubscribers {

    private GetAllSubscribersPort getAllSubscribersPort;

    public GetAllSubscribersService(GetAllSubscribersPort getAllSubscribersPort) {
        this.getAllSubscribersPort = getAllSubscribersPort;
    }

    @Override
    public List<SubscriptionRequest> execute() {

        return getAllSubscribersPort.getAllSubscribers();
    }
}
