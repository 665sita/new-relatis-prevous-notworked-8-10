package com.relatis.admin.domain.service.subscription;

import java.util.List;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.SubscriptionRequest;
import com.relatis.admin.domain.port.incoming.subscription.GetAllByOrgNameOrEmail;
import com.relatis.admin.domain.port.outgoing.subscription.GetAllByOrgNameOrEmailPort;

@Service
public class GetAllByOrgNameOrEmailService implements GetAllByOrgNameOrEmail{

	private GetAllByOrgNameOrEmailPort getAllByOrgNameOrEmailPort;
	
	public GetAllByOrgNameOrEmailService(GetAllByOrgNameOrEmailPort getAllByOrgNameOrEmailPort) {
		this.getAllByOrgNameOrEmailPort = getAllByOrgNameOrEmailPort;
	}
	@Override
	public List<SubscriptionRequest> execute(String input) {
		return getAllByOrgNameOrEmailPort.getAllByOrgNameOrEmail(input);
	}

}
