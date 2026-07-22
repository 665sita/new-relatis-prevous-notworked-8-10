package com.relatis.admin.domain.service.subscription;

import java.util.List;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.SubscriptionRequest;
import com.relatis.admin.domain.port.incoming.subscription.GetAllNewSubscribers;
import com.relatis.admin.domain.port.outgoing.subscription.GetAllNewSubscribersPort;

@Service
public class GetAllNewSubscribersService implements GetAllNewSubscribers{

	private GetAllNewSubscribersPort getAllNewSubscribersPort;
	
	public GetAllNewSubscribersService(GetAllNewSubscribersPort getAllNewSubscribersPort) {
		this.getAllNewSubscribersPort = getAllNewSubscribersPort;
	}	
    @Override
    public List<SubscriptionRequest> execute(String input) {
        return getAllNewSubscribersPort.getAllNewSubscribers(input);
    }
}

//@Service
//public class GetAllNewSubscribersService implements GetAllNewSubscribers {
//
//	private GetAllByOrgNameOrEmailPort getAllByOrgNameOrEmailPort;
//
//	public GetAllNewSubscribersService(GetAllByOrgNameOrEmailPort getAllByOrgNameOrEmailPort) {
//		this.getAllByOrgNameOrEmailPort = getAllByOrgNameOrEmailPort;
//	}
//
//	@Override
//	public List<SubscriptionRequest> execute(String input) {
//		List<SubscriptionRequest> allSubscribers = getAllByOrgNameOrEmailPort.getAllByOrgNameOrEmail(input);
//		return allSubscribers.stream().filter(
//				subscriber -> subscriber.getActivationstatus().equalsIgnoreCase(ActivationStatusType.NEW.name()))
//				.collect(Collectors.toList());
//
//	}
//}
