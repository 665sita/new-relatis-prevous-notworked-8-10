package com.relatis.admin.domain.service.subscription;

import java.util.List;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.SubscriptionRequest;
import com.relatis.admin.domain.port.incoming.subscription.GetAllSuspendedSubscribers;
import com.relatis.admin.domain.port.outgoing.subscription.GetAllSuspendedSubscribersPort;

@Service
public class GetAllSuspendedSubscribersService implements GetAllSuspendedSubscribers{

	private GetAllSuspendedSubscribersPort getAllSuspendedSubscribersPort;
	
	public GetAllSuspendedSubscribersService(GetAllSuspendedSubscribersPort getAllSuspendedSubscribersPort) {
		this.getAllSuspendedSubscribersPort = getAllSuspendedSubscribersPort;
	}
	
	@Override
	public List<SubscriptionRequest> execute(String input) {
		return getAllSuspendedSubscribersPort.getAllSuspendedSubscribers(input);
	}

}
