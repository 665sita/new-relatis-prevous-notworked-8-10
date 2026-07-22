//package com.relatis.admin.domain.service.subscription;
//
//import java.io.IOException;
//
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.relatis.admin.domain.model.SubscriptionFor;
//import com.relatis.admin.domain.port.incoming.subscription.AddNewSubscriptionFor;
//import com.relatis.admin.domain.port.outgoing.subscription.AddNewSubscriptionForPort;
//
//@Service
//public class AddNewSubscriptionForService implements AddNewSubscriptionFor{
//
//    private AddNewSubscriptionForPort addNewSubscriptionForPort;
//
//    public AddNewSubscriptionForService(AddNewSubscriptionForPort addNewSubscriptionForPort) {
//        this.addNewSubscriptionForPort = addNewSubscriptionForPort;
//    }
//
//    public SubscriptionFor execute(String applicationName, String clientUrl, String sourceApp, String displayText, String iconExtension, MultipartFile icon) throws IOException {
//
//        return addNewSubscriptionForPort.addNewSubscriberFor(applicationName, clientUrl, sourceApp, displayText, iconExtension, icon);
//    }
//}


