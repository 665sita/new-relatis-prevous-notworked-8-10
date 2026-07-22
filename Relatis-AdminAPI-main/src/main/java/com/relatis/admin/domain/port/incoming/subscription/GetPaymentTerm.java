package com.relatis.admin.domain.port.incoming.subscription;

import java.util.List;

import com.relatis.admin.domain.model.PaymentTerm;

public interface GetPaymentTerm {

	List<PaymentTerm> execute();
}
