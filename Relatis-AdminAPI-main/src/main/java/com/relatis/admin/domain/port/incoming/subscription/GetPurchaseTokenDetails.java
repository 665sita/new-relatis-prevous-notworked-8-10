package com.relatis.admin.domain.port.incoming.subscription;

import java.util.List;

import com.relatis.admin.domain.model.PurchaseTokenDetails;

public interface GetPurchaseTokenDetails {

	List<PurchaseTokenDetails> execute();
}
