package com.relatis.admin.application.adapter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.relatis.admin.domain.model.LicenseTerm;
import com.relatis.admin.domain.model.PaymentTerm;
import com.relatis.admin.domain.model.PurchaseTokenDetails;
import com.relatis.admin.domain.model.SubscriptionFor;
import com.relatis.admin.domain.model.SubscriptionRequest;
import com.relatis.admin.domain.port.incoming.subscription.AddNewSubscription;
import com.relatis.admin.domain.port.incoming.subscription.EditSubscription;
import com.relatis.admin.domain.port.incoming.subscription.GetAllActiveSubscribers;
import com.relatis.admin.domain.port.incoming.subscription.GetAllByOrgNameOrEmail;
import com.relatis.admin.domain.port.incoming.subscription.GetAllNewSubscribers;
import com.relatis.admin.domain.port.incoming.subscription.GetAllSubscribers;
import com.relatis.admin.domain.port.incoming.subscription.GetAllSuspendedSubscribers;
import com.relatis.admin.domain.port.incoming.subscription.GetLicenseTerm;
import com.relatis.admin.domain.port.incoming.subscription.GetPaymentTerm;
import com.relatis.admin.domain.port.incoming.subscription.GetPurchaseTokenDetails;
import com.relatis.admin.domain.port.incoming.subscription.GetSubscriberById;
import com.relatis.admin.domain.port.incoming.subscription.GetSubscriptionFor;
import com.relatis.admin.domain.port.incoming.subscription.UpdateSubscriptionStatus;
import com.relatis.admin.domain.service.subscription.ActivationStatusType;
import com.relatis.admin.infrastructure.adapter.user.TokenValidatonAdapter;


@RestController
@RequestMapping("/subscription")
@CrossOrigin
public class SubscriptionRequestAdapter {

    private static final Logger logger = LoggerFactory.getLogger(SubscriptionRequestAdapter.class);

    private AddNewSubscription addNewSubscription;
    private EditSubscription editSubscription;
    private GetAllSubscribers getAllSubscribers;
    private GetSubscriberById getSubscriberById;
    private UpdateSubscriptionStatus updateSubscriptionStatus;
    private TokenValidatonAdapter tokenValidatonAdapter;
    private GetSubscriptionFor getSubscriptionFor;
    private GetLicenseTerm getLicenseTerm;
    private GetAllByOrgNameOrEmail getAllByOrgNameOrEmail;
    private GetAllNewSubscribers getAllNewSubscribers;
    private GetAllActiveSubscribers getAllActiveSubscribers;
    private GetAllSuspendedSubscribers getAllSuspendedSubscribers;
    private GetPaymentTerm getPaymentTerm;
    private GetPurchaseTokenDetails getPurchaseTokenDetails;
    //private AddNewSubscriptionFor addNewSubscriptionFor;
    
    public SubscriptionRequestAdapter(AddNewSubscription addNewSubscription,
    		EditSubscription editSubscription, GetAllSubscribers getAllSubscribers,
    		GetSubscriberById getSubscriberById ,UpdateSubscriptionStatus updateSubscriptionStatus,
    		TokenValidatonAdapter tokenValidatonAdapter, GetSubscriptionFor getSubscriptionFor, 
    		GetLicenseTerm getLicenseTerm, GetAllByOrgNameOrEmail getAllByOrgNameOrEmail,
    		GetAllNewSubscribers getAllNewSubscribers, GetAllActiveSubscribers getAllActiveSubscribers,
    		GetAllSuspendedSubscribers getAllSuspendedSubscribers,GetPaymentTerm getPaymentTerm,
    		GetPurchaseTokenDetails getPurchaseTokenDetails) {  //, AddNewSubscriptionFor addNewSubscriptionFor) {
        this.addNewSubscription = addNewSubscription;
        this.editSubscription = editSubscription;
        this.getAllSubscribers = getAllSubscribers;
        this.updateSubscriptionStatus = updateSubscriptionStatus;
        this.tokenValidatonAdapter = tokenValidatonAdapter;
        this.getSubscriberById = getSubscriberById;
        this.getSubscriptionFor = getSubscriptionFor;
        this.getLicenseTerm = getLicenseTerm;
        this.getAllByOrgNameOrEmail = getAllByOrgNameOrEmail;
        this.getAllNewSubscribers = getAllNewSubscribers;
        this.getAllActiveSubscribers = getAllActiveSubscribers;
        this.getAllSuspendedSubscribers = getAllSuspendedSubscribers;
        this.getPaymentTerm = getPaymentTerm;
        this.getPurchaseTokenDetails = getPurchaseTokenDetails;
        //this.addNewSubscriptionFor = addNewSubscriptionFor;
    }

    @PostMapping("/addNew")
    public ResponseEntity<SubscriptionRequest> AddNewSubscriber(@RequestBody SubscriptionRequest subscriptionRequest, @RequestHeader("authToken") String authToken) {
        logger.info(": :Received add new subscriber request: :");
        tokenValidatonAdapter.isTokenValid(authToken);
        return ResponseEntity.ok().body(addNewSubscription.execute(subscriptionRequest));
    }

    @PutMapping("/update")
    public ResponseEntity<SubscriptionRequest> EditSubscriptionById(@RequestBody SubscriptionRequest subscriptionRequest, @RequestHeader("authToken") String authToken) {
        logger.info(": :Received edit subscriber request: :");
        tokenValidatonAdapter.isTokenValid(authToken);
        return ResponseEntity.ok().body(editSubscription.execute(subscriptionRequest));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<SubscriptionRequest>> GetAllSubscribers(@RequestHeader("authToken") String authToken) {
        logger.info(": :Received get all subscriber request: :");
        tokenValidatonAdapter.isTokenValid(authToken);
        return ResponseEntity.ok().body(getAllSubscribers.execute());
    }

    @GetMapping("/getSubscriber")
    public ResponseEntity<SubscriptionRequest> GetSubscriberById(@RequestParam Long id, @RequestHeader("authToken") String authToken) {
        logger.info(": :Received subscriber by id request: :");
        tokenValidatonAdapter.isTokenValid(authToken);
        return ResponseEntity.ok().body(getSubscriberById.execute(id));
    }

    @PutMapping("/update/status")
    public ResponseEntity<SubscriptionRequest> UpdateSubscriptionStatusById(@RequestBody SubscriptionRequest subscriptionRequest, @RequestHeader("authToken") String authToken) {
        logger.info(": :Received subscriber status update request: :");
        tokenValidatonAdapter.isTokenValid(authToken);
        return ResponseEntity.ok().body(updateSubscriptionStatus.execute(subscriptionRequest));
    }
    
    @GetMapping("/getSubscriptionFor")
    public ResponseEntity<List<SubscriptionFor>> getSubscriptionFor(@RequestHeader("authToken") String authToken){
    	logger.info(": : Recived get all subscription for : :");
    	tokenValidatonAdapter.isTokenValid(authToken);
    	return ResponseEntity.ok().body(getSubscriptionFor.execute());
    }
    
    @GetMapping("/getLicenseTerm")
    public ResponseEntity<List<LicenseTerm>> getLicenseTerm(@RequestHeader("authToken") String authToken){
    	logger.info(": : Recived get all License Term : :");
    	tokenValidatonAdapter.isTokenValid(authToken);
    	return ResponseEntity.ok().body(getLicenseTerm.execute());
    }
    @GetMapping("/getPaymentTerm")
    public ResponseEntity<List<PaymentTerm>> getPaymentTerm(@RequestHeader("authToken") String authToken){
    	logger.info(": : Recived get all Payment Term : :");
    	tokenValidatonAdapter.isTokenValid(authToken);
    	return ResponseEntity.ok().body(getPaymentTerm.execute());
    }

    @GetMapping("/getPurchaseTokenDetails")
    public ResponseEntity<List<PurchaseTokenDetails>> getPurchaseTokenDetails(@RequestHeader("authToken") String authToken){
    	logger.info(": : Recived get all PurchaseTokenDetails : :");
    	tokenValidatonAdapter.isTokenValid(authToken);
    	return ResponseEntity.ok().body(getPurchaseTokenDetails.execute());
    }
//    @GetMapping("/getAllByOrgNameOrEmail")
//    public ResponseEntity<List<SubscriptionRequest>> getAllByOrgNameOrEmail(@RequestParam String input, @RequestHeader("authToken") String authToken) {
//        logger.info(": :Received subscriber by orgName or email : :");
//        tokenValidatonAdapter.isTokenValid(authToken);
//        return ResponseEntity.ok().body(getAllByOrgNameOrEmail.execute(input));
//    }
    
    @GetMapping("/getAllByOrgNameOrEmail")
    public ResponseEntity<Map<String, Object>> getAllByOrgNameOrEmail(@RequestParam String input, @RequestHeader("authToken") String authToken) {
        logger.info(": :Received subscriber by orgName or email : :");
        tokenValidatonAdapter.isTokenValid(authToken);
        List<SubscriptionRequest> subscribers = getAllByOrgNameOrEmail.execute(input);

        Map<String, Long> counts = subscribers.stream().collect(Collectors.groupingBy(SubscriptionRequest::getActivationstatus, Collectors.counting()));
        long allCount = subscribers.size();
        long newCount = counts.getOrDefault(ActivationStatusType.NEW.name(), 0L);
        long activeCount = counts.getOrDefault(ActivationStatusType.ACTIVE.name(), 0L);
        long suspendedCount = counts.getOrDefault(ActivationStatusType.SUSPENDED.name(), 0L);

        Map<String, Object> response = new HashMap<>();
        response.put("subscribers", subscribers);
        response.put("counts", Map.of(
            "all", allCount,
            "new", newCount,
            "active", activeCount,
            "suspended", suspendedCount
        ));

        return ResponseEntity.ok().body(response);
    }
    
//    @GetMapping("/getAllNewSubscribers")
//    public ResponseEntity<List<SubscriptionRequest>> getAllNewSubscribers(@RequestHeader("authToken") String authToken){
//    	logger.info(": : Recived get all new susbcribers : :");
//    	tokenValidatonAdapter.isTokenValid(authToken);
//    	return ResponseEntity.ok().body(getAllNewSubscribers.execute());
//    }    
    
    @GetMapping("/getAllNewSubscribers")
    public ResponseEntity<List<SubscriptionRequest>> getAllNewSubscribers(
            @RequestParam String input, @RequestHeader("authToken") String authToken) {
        logger.info(": : Received get all new subscribers : :");
        tokenValidatonAdapter.isTokenValid(authToken);
        List<SubscriptionRequest> subscribers = getAllNewSubscribers.execute(input);
        return ResponseEntity.ok().body(subscribers);
    }
    
    @GetMapping("/getAllActiveSubscribers")
    public ResponseEntity<List<SubscriptionRequest>> getAllActiveSubscribers(
            @RequestParam String input, @RequestHeader("authToken") String authToken) {
        logger.info(": : Received get all active subscribers : :");
        tokenValidatonAdapter.isTokenValid(authToken);
        List<SubscriptionRequest> subscribers = getAllActiveSubscribers.execute(input);
        return ResponseEntity.ok().body(subscribers);
    }
    
    @GetMapping("/getAllSuspendedSubscribers")
    public ResponseEntity<List<SubscriptionRequest>> getAllSuspendedSubscribers(
            @RequestParam String input, @RequestHeader("authToken") String authToken) {
        logger.info(": : Received get all suspended subscribers : :");
        tokenValidatonAdapter.isTokenValid(authToken);
        List<SubscriptionRequest> subscribers = getAllSuspendedSubscribers.execute(input);
        return ResponseEntity.ok().body(subscribers);
    }    
    

//    @PostMapping("/addNewSubscriptionFor")
//    public ResponseEntity<SubscriptionFor> AddNewSubscriptionFor(@ModelAttribute SubscriptionFor subscriptionFor) {
//        logger.info(": :Received add new subscriberFor request: :");
//       // tokenValidatonAdapter.isTokenValid(authToken);
//        return ResponseEntity.ok().body(addNewSubscriptionFor.execute(subscriptionFor));
//    }

    
}
