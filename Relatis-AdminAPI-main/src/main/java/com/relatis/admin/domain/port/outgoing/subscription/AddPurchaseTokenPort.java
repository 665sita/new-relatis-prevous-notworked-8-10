package com.relatis.admin.domain.port.outgoing.subscription;

import com.relatis.admin.domain.model.PurchaseTokenDetails;

public interface AddPurchaseTokenPort {

    PurchaseTokenDetails addPurchaseTokenPort(PurchaseTokenDetails purchaseTokenDetails);

}
