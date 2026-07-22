package com.relatis.admin.domain.port.outgoing.subscription;

import java.util.List;

import com.relatis.admin.domain.model.PaymentTerm;


public interface GetPaymentTermPort {

	List<PaymentTerm> getPaymentTerm();
	
}
