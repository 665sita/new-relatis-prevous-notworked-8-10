package com.relatis.admin.domain.service.subscription;

import java.util.List;

import org.springframework.stereotype.Service;

import com.relatis.admin.domain.model.PaymentTerm;
import com.relatis.admin.domain.port.incoming.subscription.GetPaymentTerm;
import com.relatis.admin.domain.port.outgoing.subscription.GetPaymentTermPort;

@Service
public class GetPaymentTermService implements GetPaymentTerm{

	private GetPaymentTermPort getPaymentTermPort;
	
	public GetPaymentTermService(GetPaymentTermPort getPaymentTermPort) {
      this.getPaymentTermPort = getPaymentTermPort;
  }
		
	@Override
	public List<PaymentTerm> execute() {
		
		return getPaymentTermPort.getPaymentTerm();
	}
	
}
