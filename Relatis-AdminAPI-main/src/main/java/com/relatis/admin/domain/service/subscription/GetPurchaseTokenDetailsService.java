package com.relatis.admin.domain.service.subscription;

import java.util.List;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.PurchaseTokenDetails;
import com.relatis.admin.domain.port.incoming.subscription.GetPurchaseTokenDetails;
import com.relatis.admin.domain.port.outgoing.subscription.GetPurchaseTokenPort;

@Service
public class GetPurchaseTokenDetailsService implements GetPurchaseTokenDetails{

	private GetPurchaseTokenPort getPurchaseTokenPort;
	
	public GetPurchaseTokenDetailsService(GetPurchaseTokenPort getPurchaseTokenPort) {
      this.getPurchaseTokenPort = getPurchaseTokenPort;
  }
		
	@Override
	public List<PurchaseTokenDetails> execute() {
		
		return getPurchaseTokenPort.getPurchaseTokenDetails();
	}
	
}
