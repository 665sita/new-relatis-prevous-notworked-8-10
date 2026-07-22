package com.relatis.admin.domain.service.subscription;

import java.util.List;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.SubscriptionRequest;
import com.relatis.admin.domain.port.incoming.subscription.GetAllActiveSubscribers;
import com.relatis.admin.domain.port.outgoing.subscription.GetAllActiveSubscribersPort;

@Service
public class GetAllActiveSubscribersService implements GetAllActiveSubscribers{

	private GetAllActiveSubscribersPort getAllActiveSubscribersPort;
	
	public GetAllActiveSubscribersService(GetAllActiveSubscribersPort getAllActiveSubscribersPort) {
		this.getAllActiveSubscribersPort = getAllActiveSubscribersPort;
	}
	
	@Override
	public List<SubscriptionRequest> execute(String input) {

		return getAllActiveSubscribersPort.getAllActiveSubscribers(input);
	}

}

