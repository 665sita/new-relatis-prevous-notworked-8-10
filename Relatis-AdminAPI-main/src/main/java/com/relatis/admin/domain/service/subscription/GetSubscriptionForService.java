package com.relatis.admin.domain.service.subscription;

import java.util.List;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.SubscriptionFor;
import com.relatis.admin.domain.port.incoming.subscription.GetSubscriptionFor;
import com.relatis.admin.domain.port.outgoing.subscription.GetSubscriptionForPort;

@Service
public class GetSubscriptionForService implements GetSubscriptionFor {

	private GetSubscriptionForPort getSubscriptionForPort;
	
    public GetSubscriptionForService(GetSubscriptionForPort getSubscriptionForPort) {
        this.getSubscriptionForPort = getSubscriptionForPort;
    }
	@Override
	public List<SubscriptionFor> execute() {
	
		return getSubscriptionForPort.getSubscriptionFor();
	}

}
