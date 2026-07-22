package com.relatis.admin.domain.port.outgoing.subscription;

import java.util.List;

import com.relatis.admin.domain.model.PurchaseTokenDetails;


public interface GetPurchaseTokenPort {

	List<PurchaseTokenDetails> getPurchaseTokenDetails();
	
}
