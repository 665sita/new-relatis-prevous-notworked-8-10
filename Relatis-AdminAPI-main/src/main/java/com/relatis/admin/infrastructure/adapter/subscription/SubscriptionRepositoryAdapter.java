package com.relatis.admin.infrastructure.adapter.subscription;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import com.google.gson.Gson;
import com.relatis.admin.domain.commonutils.RelatisUtility;
import com.relatis.admin.domain.customExceptions.FailedToAddSubscriberException;
import com.relatis.admin.domain.customExceptions.FailedToGetAllLicenseTermException;
import com.relatis.admin.domain.customExceptions.FailedToGetAllSubscribersException;
import com.relatis.admin.domain.customExceptions.FailedToGetAllSubscriptionForException;
import com.relatis.admin.domain.customExceptions.FailedToUpdateSubscriberDetailsException;
import com.relatis.admin.domain.customExceptions.SubscriberExistException;
import com.relatis.admin.domain.model.LicenseTerm;
import com.relatis.admin.domain.model.PaymentTerm;
import com.relatis.admin.domain.model.PurchaseTokenDetails;
import com.relatis.admin.domain.model.SSOSubscriptionRequest;
import com.relatis.admin.domain.model.SubscriptionFor;
import com.relatis.admin.domain.model.SubscriptionRequest;
import com.relatis.admin.domain.model.UserStatusDTO;
import com.relatis.admin.domain.port.outgoing.subscription.AddNewSubscriptionPort;
import com.relatis.admin.domain.port.outgoing.subscription.AddPurchaseTokenPort;
import com.relatis.admin.domain.port.outgoing.subscription.EditSubscriptionPort;
import com.relatis.admin.domain.port.outgoing.subscription.GetAllActiveSubscribersPort;
import com.relatis.admin.domain.port.outgoing.subscription.GetAllByOrgNameOrEmailPort;
import com.relatis.admin.domain.port.outgoing.subscription.GetAllNewSubscribersPort;
import com.relatis.admin.domain.port.outgoing.subscription.GetAllSubscribersPort;
import com.relatis.admin.domain.port.outgoing.subscription.GetAllSuspendedSubscribersPort;
import com.relatis.admin.domain.port.outgoing.subscription.GetLicenseTermPort;
import com.relatis.admin.domain.port.outgoing.subscription.GetPaymentTermPort;
import com.relatis.admin.domain.port.outgoing.subscription.GetPurchaseTokenPort;
import com.relatis.admin.domain.port.outgoing.subscription.GetSubscriberByIdPort;
import com.relatis.admin.domain.port.outgoing.subscription.GetSubscriptionForPort;
import com.relatis.admin.domain.port.outgoing.subscription.UpdateSubscriptionPort;
import com.relatis.admin.domain.service.subscription.ActivationStatusType;
import com.relatis.admin.infrastructure.configuration.sso.SSOConfiguration;
import com.relatis.admin.infrastructure.database.entity.LicenseTermEntity;
import com.relatis.admin.infrastructure.database.entity.PaymentTermEntity;
import com.relatis.admin.infrastructure.database.entity.PurchaseTokenDetailEntity;
import com.relatis.admin.infrastructure.database.entity.SubscriptionForEntity;
import com.relatis.admin.infrastructure.database.entity.SubscriptionRequestEntity;
import com.relatis.admin.infrastructure.database.repository.AppUserRepository;
import com.relatis.admin.infrastructure.database.repository.LicenseTermRepository;
import com.relatis.admin.infrastructure.database.repository.PaymentTermRepository;
import com.relatis.admin.infrastructure.database.repository.PurchaseTokenDetailsRepository;
import com.relatis.admin.infrastructure.database.repository.SubscriptionForRepository;
import com.relatis.admin.infrastructure.database.repository.SubscriptionRepository;
import com.relatis.admin.infrastructure.security.sso.SSOInteractor;

/**
 * This Adapter is responsible for handling the Subscription datasource operations.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */
@Component
public class SubscriptionRepositoryAdapter implements AddNewSubscriptionPort, 
EditSubscriptionPort, GetAllSubscribersPort, GetSubscriberByIdPort, UpdateSubscriptionPort, 
GetSubscriptionForPort, GetLicenseTermPort, GetAllByOrgNameOrEmailPort, GetAllNewSubscribersPort,
GetAllActiveSubscribersPort, GetAllSuspendedSubscribersPort,GetPaymentTermPort,
GetPurchaseTokenPort,AddPurchaseTokenPort { //, AddNewSubscriptionForPort {  

	private final SubscriptionRepository subscriptionRepository;
    SubscriptionForRepository subscriptionForRepository;
    LicenseTermRepository licenseTermRepository;
    PaymentTermRepository paymentTermRepository;
    SSOInteractor ssoInteractor;
    SSOConfiguration ssoConfiguration;
    AppUserRepository appUserRepository;
    PurchaseTokenDetailsRepository purchaseTokenDetailsRepository;
   // Predicate<SubscriptionRequestEntity> isUserExist = user -> (user.getId() > 0) && Objects.nonNull(user.getId());
    
    Predicate<SubscriptionRequestEntity> isUserExist = user -> Objects.nonNull(user.getId()) && user.getId() > 0;
    private static final String COMMA_SEPERATOR = ",";
    private static final int ADDRESS_MIN_LENGTH = 10;

    public SubscriptionRepositoryAdapter(SubscriptionRepository subscriptionRepository) {
    	this.subscriptionRepository = subscriptionRepository;
    }
    
    @Autowired
    public SubscriptionRepositoryAdapter(SubscriptionRepository subscriptionRepository, 
    		SubscriptionForRepository subscriptionForRepository, LicenseTermRepository licenseTermRepository, 
    		SSOInteractor ssoInteractor, SSOConfiguration ssoConfiguration,
    		PaymentTermRepository paymentTermRepository,AppUserRepository appUserRepository,
    		PurchaseTokenDetailsRepository purchaseTokenDetailsRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.subscriptionForRepository = subscriptionForRepository;
        this.licenseTermRepository = licenseTermRepository;
        this.paymentTermRepository = paymentTermRepository;
        this.ssoInteractor = ssoInteractor;
        this.ssoConfiguration = ssoConfiguration;
        this.appUserRepository = appUserRepository;
        this.purchaseTokenDetailsRepository = purchaseTokenDetailsRepository;
    }

    @Override
    public SubscriptionRequest addNewSubscriber(SubscriptionRequest subscriptionRequest) {

    	if(subscriptionRequest.getOrganizationName()!=null) {
    		if (subscriptionRepository.findById(subscriptionRequest.getId()).isPresent() || subscriptionRepository.findByNameAndType(subscriptionRequest.getOrganizationName(),subscriptionRequest.getOrgType()).isPresent()) {
                throw new SubscriberExistException("Subscriber already exist in the system-" + subscriptionRequest.getId());
            }
    	}
        if(subscriptionRequest.getPaymentTerm()!=null)
        subscriptionRequest.setPaymentTermId(Integer.valueOf(subscriptionRequest.getPaymentTerm()));
    	
        SubscriptionRequestEntity subscriptionRequestEntity = subscriptionDtoToEntity.apply(subscriptionRequest);
        return saveOrUpdateSubscriber(subscriptionRequestEntity, isUserExist, true);
    }

    @Override
    public SubscriptionRequest editExistingSubscribersById(SubscriptionRequest subscriptionRequest) {

        SubscriptionRequestEntity subscriptionRequestEntity = subscriptionRepository.findById(subscriptionRequest.getId()).orElseThrow(() -> new FailedToUpdateSubscriberDetailsException("Subscriber ID not found in the system"));

        boolean notifySSO = false;
        if(subscriptionRequestEntity.getActivationstatus() != ActivationStatusType.convertActivationTypeToCode(subscriptionRequest.getActivationstatus()) && 
        		(subscriptionRequest.getActivationstatus() == ActivationStatusType.ACTIVE.name()||subscriptionRequest.getActivationstatus() == ActivationStatusType.SUSPENDED.name())) {
        	notifySSO = true;
        }
        if(subscriptionRequestEntity.getLicenceTermId() != subscriptionRequest.getLicenceTermId()) {
        	notifySSO = true;
        }
        
        subscriptionRequestEntity.setEmail(subscriptionRequest.getEmail());
        subscriptionRequestEntity.setPhoneNumber(subscriptionRequest.getPhoneNumber());
        subscriptionRequestEntity.setActivationstatus(ActivationStatusType.convertActivationTypeToCode(subscriptionRequest.getActivationstatus()));
        subscriptionRequestEntity.setExpirydatetime(subscriptionRequest.getExpirydatetime());
        subscriptionRequestEntity.setLocation(subscriptionRequest.getLocation());
        subscriptionRequestEntity.setAdminName(subscriptionRequest.getAdminName());
        subscriptionRequestEntity.setAdminId(subscriptionRequest.getAdminId());
        subscriptionRequestEntity.setContactPerson(subscriptionRequest.getContactPerson());
        subscriptionRequestEntity.setAddress(subscriptionRequest.getAddress());
        subscriptionRequestEntity.setLicenceTermId(subscriptionRequest.getLicenceTermId());
        subscriptionRequestEntity.setPaymentTermId(Integer.valueOf(subscriptionRequest.getPaymentTerm()));
        subscriptionRequestEntity.setSubscriptionFor(convertArrayToStringByDelimeter(subscriptionRequest.getSubscriptionFor(), COMMA_SEPERATOR));
        subscriptionRequestEntity.setToken(subscriptionRequest.getToken());
        subscriptionRequestEntity.setOrgType(subscriptionRequest.getOrgType());
        
        return saveOrUpdateSubscriber(subscriptionRequestEntity, isUserExist, notifySSO);
    }

    public List<SubscriptionRequest> getAllSubscribers() {

        return Optional.ofNullable(subscriptionRepository.findAll())
                .orElseThrow(() -> new FailedToGetAllSubscribersException("No subscribers found in the system!"))
                .stream()
                .map(entity -> {
                    SubscriptionRequest dto = subscriptionEntityToDto.apply(entity);
                    if(entity.getLicenceTermId()!=null) {

                        LicenseTermEntity licenseTerm = licenseTermRepository
                                .findById(entity.getLicenceTermId())
                                .orElse(null);
                        dto.setLicenceTermObj(licenseTerm);
                        
                    }
                    if(entity.getPaymentTermId()!=null) {
                    	PaymentTermEntity paymentTerm = paymentTermRepository
                                .findById(entity.getPaymentTermId())
                                .orElse(null);

                         dto.setPaymentTermObj(paymentTerm);
                    }
                    if (entity.getSubscriptionFor() != null && !entity.getSubscriptionFor().isEmpty()) {

                        List<Integer> ids = Arrays.stream(entity.getSubscriptionFor().split(","))
                                .map(String::trim)
                                .map(Integer::parseInt)
                                .collect(Collectors.toList());

                        List<SubscriptionForEntity> subscriptions =
                                StreamSupport.stream(
                                        subscriptionForRepository.findAllById(ids).spliterator(), false)
                                .collect(Collectors.toList());
                        dto.setSubscriptions(subscriptions);
                    }
                    UserStatusDTO status = appUserRepository.getOrgStats(dto.getOrgid());
                    dto.setUserStatus(status);
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public SubscriptionRequest getSubscriberById(Long id) {
        SubscriptionRequestEntity subscriptionRequestEntity = subscriptionRepository.findById(id).orElseThrow(() -> new FailedToUpdateSubscriberDetailsException("Subscriber not found in the system-" + id));
        return subscriptionEntityToDto.apply(subscriptionRequestEntity);
    }

    public SubscriptionRequest updateSubscriptionStatusById(SubscriptionRequest subscriptionRequest) {
        SubscriptionRequestEntity subscriptionRequestEntity = subscriptionRepository.findById(subscriptionRequest.getId()).orElseThrow(() -> new FailedToUpdateSubscriberDetailsException("Subscriber not found in the system-" + subscriptionRequest.getAdminId()));
        
        boolean notifySSO = false;
        if(subscriptionRequestEntity.getActivationstatus() != ActivationStatusType.convertActivationTypeToCode(subscriptionRequest.getActivationstatus()) && 
        		(subscriptionRequest.getActivationstatus() == ActivationStatusType.ACTIVE.name()||subscriptionRequest.getActivationstatus() == ActivationStatusType.SUSPENDED.name())) {
        	notifySSO = true;
        }
 
        if(subscriptionRequestEntity.getLicenceTermId() != subscriptionRequest.getLicenceTermId()) {
        	notifySSO = true;
        }

        subscriptionRequestEntity.setActivationstatus(ActivationStatusType.convertActivationTypeToCode(subscriptionRequest.getActivationstatus()));
        return saveOrUpdateSubscriber(subscriptionRequestEntity, isUserExist, notifySSO);
    }

    private Function<SubscriptionRequestEntity, SubscriptionRequest> subscriptionEntityToDto = subscriptionEntity -> {
        SubscriptionRequest subscriptionReqDto = new SubscriptionRequest();
        if(subscriptionEntity.getTokenCount()==null) {
        	//TO-DO count should be in Properties file
        	subscriptionEntity.setTokenCount(1000);
        }
        BeanUtils.copyProperties(subscriptionEntity, subscriptionReqDto);
        subscriptionReqDto.setActivationstatus(ActivationStatusType.convertActivationCodeToType(subscriptionEntity.getActivationstatus()));
        subscriptionReqDto.setSubscriptionFor(convertStringToArrayByDelimeter(subscriptionEntity.getSubscriptionFor(), COMMA_SEPERATOR));
        return subscriptionReqDto;
    };

    private Function<SubscriptionRequest, SubscriptionRequestEntity> subscriptionDtoToEntity = subscriptionDto -> {
        SubscriptionRequestEntity subscriptionEntity = new SubscriptionRequestEntity();
        BeanUtils.copyProperties(subscriptionDto, subscriptionEntity);
        if(subscriptionDto.getActivationstatus()!=null)
        subscriptionEntity.setActivationstatus(ActivationStatusType.convertActivationTypeToCode(subscriptionDto.getActivationstatus()));
        if(subscriptionDto.getSubscriptionFor()!=null)
        	subscriptionEntity.setSubscriptionFor(convertArrayToStringByDelimeter(subscriptionDto.getSubscriptionFor(), COMMA_SEPERATOR));
        else 
        	subscriptionEntity.setSubscriptionFor(convertArrayToStringByDelimeter(List.of(1), COMMA_SEPERATOR));
        return subscriptionEntity;
    };
    
    private Function<SubscriptionForEntity, SubscriptionFor> subscriptionForEntityToDto = subscriptionForEntity -> {
    	SubscriptionFor subscriptionForDto = new SubscriptionFor();
        BeanUtils.copyProperties(subscriptionForEntity, subscriptionForDto);
        return subscriptionForDto;
    };
    
    private Function<LicenseTermEntity, LicenseTerm> licenseTermEntityToDto = licenseTermEntity -> {
    	LicenseTerm licenseTermDto = new LicenseTerm();
        BeanUtils.copyProperties(licenseTermEntity, licenseTermDto);
        return licenseTermDto;
    };
    private Function<PaymentTermEntity, PaymentTerm> paymentTermEntityToDto = paymentTermEntity -> {
    	PaymentTerm paymentTermDto = new PaymentTerm();
        BeanUtils.copyProperties(paymentTermEntity, paymentTermDto);
        return paymentTermDto;
    };
    private SubscriptionRequest saveOrUpdateSubscriber(SubscriptionRequestEntity subscriptionRequestEntity, Predicate<SubscriptionRequestEntity> isUserExist, boolean notifySSO) {
        SubscriptionRequest subscriptionResponse;
        if (isUserExist.test(subscriptionRequestEntity)) {
            subscriptionResponse = subscriptionEntityToDto.apply(saveSubscriber(subscriptionRequestEntity).orElseThrow(() -> new FailedToUpdateSubscriberDetailsException("Error while updating subscriber details in the system!")));
        } else {
            subscriptionResponse = subscriptionEntityToDto.apply(saveSubscriber(subscriptionRequestEntity).orElseThrow(() -> new FailedToAddSubscriberException("Error while adding new subscriber in the system!")));
        }
        System.out.println("At SaveOrUpdate: "+subscriptionResponse.getSubscriptionFor());
        
        subscriptionResponse.setToken(subscriptionRequestEntity.getToken());
        notifySSO(subscriptionResponse);
        System.out.println("subscriptionResponse"+new Gson().toJson(subscriptionResponse));
        return subscriptionResponse;
    }

    private Optional<SubscriptionRequestEntity> saveSubscriber(SubscriptionRequestEntity subscriptionRequestEntity) {

        return Optional.of(subscriptionRepository.save(subscriptionRequestEntity));
    }

    
    private String convertArrayToStringByDelimeter(List<Integer> subscriptionFor, String delimeter) {
        if (!CollectionUtils.isEmpty(subscriptionFor)) {
            List<String> stringList = new ArrayList<>();
            for (Integer num : subscriptionFor) {
                stringList.add(String.valueOf(num));
            }
            //System.out.println("array to string ----------- "+String.join(delimeter, stringList));  //0,1
            return String.join(delimeter, stringList);
        }
        return "";
    }
//  private String convertArrayToStringByDelimeter(List<String> subscriptionFor, String delimeter) {
//  if (!CollectionUtils.isEmpty(subscriptionFor)) {
//
//      return String.join(delimeter, subscriptionFor);
//  }
//  return "";
//}
    
    
//    private List<Integer> convertStringToArrayByDelimeter(String subscriptionFor, String delimiter) {
//        List<Integer> resultList = new ArrayList<>();        
//        if (!StringUtils.isEmpty(subscriptionFor)) {
//            String[] parts = subscriptionFor.split(delimiter, -1);
//            for (String part : parts) {
//                resultList.add(Integer.parseInt(part));
//            }
//        }      
//        //System.out.println("String to array ------------- "+resultList);  //[0,1]
//        return resultList;
//    }    
    private List<Integer> convertStringToArrayByDelimeter(String subscriptionFor, String delimiter) {
        List<Integer> resultList = new ArrayList<>();
        if (!StringUtils.isEmpty(subscriptionFor)) {
            String[] parts = subscriptionFor.split(delimiter, -1);
            for (String part : parts) {
                String trimmed = part.trim();  // Remove leading/trailing spaces
                if (!trimmed.isEmpty()) {     // Ensure it's not an empty string
                    resultList.add(Integer.parseInt(trimmed));
                }
            }
        }
        return resultList;
    }
    
    
//    private List<String> convertStringToArrayByDelimeter(String subscriptionFor, String delimeter) {
//        if (!StringUtils.isEmpty(subscriptionFor)) {
//            return Arrays.asList(subscriptionFor.split(delimeter, -1));
//        }
//        return Collections.emptyList();
//    }
    
    private void notifySSO(SubscriptionRequest subscriptionRequest) {
        try {
			if (subscriptionRequest.getActivationstatus().equalsIgnoreCase(ActivationStatusType.ACTIVE.name())
					||subscriptionRequest.getActivationstatus().equalsIgnoreCase(ActivationStatusType.SUSPENDED.name())) {       //Will notify to SSo only if the activation status is "ACTIVE" or "SUSPENDED".        
			 
				for(Integer subscriptionFor : subscriptionRequest.getSubscriptionFor()) {	
			    //String url = new StringBuilder(ssoConfiguration.getBaseUrl()).append(ssoConfiguration.getCreateOrUpdate()).toString();    //Construct url for create subscription.
			    String url=subscriptionForRepository.findUrlById(subscriptionFor);   
			    System.out.println("url,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,, "+url);
			    
			    String sourceApp=subscriptionForRepository.findSourceAppById(subscriptionFor);
				//System.out.println("sourceApp "+sourceApp); 
			    
			    SSOSubscriptionRequest ssoSubscriptionRequest = new SSOSubscriptionRequest();
			    ssoSubscriptionRequest.setOrganizationName(subscriptionRequest.getOrganizationName());
			    ssoSubscriptionRequest.setLocation(RelatisUtility.splitString(subscriptionRequest.getLocation(), ADDRESS_MIN_LENGTH));
			    ssoSubscriptionRequest.setAdminName(subscriptionRequest.getAdminName());
			    ssoSubscriptionRequest.setEmail(subscriptionRequest.getEmail());
			    ssoSubscriptionRequest.setPhoneNumber(subscriptionRequest.getPhoneNumber());
			    ssoSubscriptionRequest.setLicenceTermId(subscriptionRequest.getLicenceTermId());
			    ssoSubscriptionRequest.setPaymentTermId(subscriptionRequest.getPaymentTermId());
			    ssoSubscriptionRequest.setIsTrial(subscriptionRequest.getIsTrial());
			    System.out.println("At notifySSO:   ......................................................... "+subscriptionRequest.getSubscriptionFor());            
			    ssoSubscriptionRequest.setSubscriptionFor(subscriptionRequest.getSubscriptionFor().stream()
			            																		  .map(Object::toString)
			            																		  .collect(Collectors.joining(",")));
			    //StringUtils.join(subscriptionRequest.getSubscriptionFor(),",");
			    ssoSubscriptionRequest.setToken(subscriptionRequest.getToken());
			    ssoSubscriptionRequest.setOrgType(subscriptionRequest.getOrgType());
			    ssoSubscriptionRequest.setExpirydatetime(new Timestamp(subscriptionRequest.getExpirydatetime().getTime()));
			    ssoSubscriptionRequest.setSubscriptionActivation(ActivationStatusType.convertActivationTypeToCode(subscriptionRequest.getActivationstatus()));
			    ssoSubscriptionRequest.setSourceApp(sourceApp);
			    if(subscriptionRequest.getActivationstatus().equalsIgnoreCase(ActivationStatusType.SUSPENDED.name())) {
			    	//expiry should be immediate
			    	ssoSubscriptionRequest.setExpirydatetime(new Date());
			    }     
			    ssoInteractor.execute(RelatisUtility.jsonConvertor(ssoSubscriptionRequest), url);
			}
    }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
	@Override
	public List<SubscriptionFor> getSubscriptionFor() {
		Optional<List<SubscriptionForEntity>> listOfSubscriptionFor = Optional.ofNullable(subscriptionForRepository.findAll());
		return listOfSubscriptionFor.orElseThrow(() -> new FailedToGetAllSubscriptionForException("No Subscription For found in the sysytem!")).stream().map(subscriptionForEntityToDto).collect(Collectors.toList());
	}

	@Override
	public List<LicenseTerm> getLicenseTerm() {
		Optional<List<LicenseTermEntity>> listOfLicenseTerm = Optional.ofNullable(licenseTermRepository.findAll());
		return listOfLicenseTerm.orElseThrow(() -> new FailedToGetAllLicenseTermException("No License Term found in the sysytem!")).stream().map(licenseTermEntityToDto).collect(Collectors.toList());

	}	

	@Override
	public List<PaymentTerm> getPaymentTerm() {
		Optional<List<PaymentTermEntity>> listOfLicenseTerm = Optional.ofNullable(paymentTermRepository.findAll());
		return listOfLicenseTerm.orElseThrow(() -> new FailedToGetAllLicenseTermException("No Payment Term found in the sysytem!")).stream().map(paymentTermEntityToDto).collect(Collectors.toList());

	}
    public List<SubscriptionRequestEntity> findByOrganizationNameOrEmail(String input) {
    	List<SubscriptionRequestEntity> result = subscriptionRepository.findByOrganizationName(input);
        if (result.isEmpty()) {
            result = subscriptionRepository.findByEmail(input);
        }
        return result;
    }
	
	@Override
	public List<SubscriptionRequest> getAllByOrgNameOrEmail(String input) {
		SubscriptionRepositoryAdapter subscriptionRepositoryAdapter = new SubscriptionRepositoryAdapter(subscriptionRepository);
		Optional<List<SubscriptionRequestEntity>> listOfSubscriber = Optional.ofNullable(subscriptionRepositoryAdapter.findByOrganizationNameOrEmail(input));
		return listOfSubscriber.orElseThrow(() -> new FailedToGetAllSubscribersException("No organizationName or email found in the system!")).stream().map(subscriptionEntityToDto).collect(Collectors.toList());
	}

//	@Override
//	public List<SubscriptionRequest> getAllNewSubscribers() {
//		Optional<List<SubscriptionRequestEntity>> listOfAllNewSubscribers = Optional.ofNullable(subscriptionRepository.findAllSubscribers(1));
//		return listOfAllNewSubscribers.orElseThrow(() -> new FailedToGetAllSubscribersException("No new subscribers found in the sysytem!")).stream().map(subscriptionEntityToDto).collect(Collectors.toList());
//	}	
//	@Override
//	public List<SubscriptionRequest> getAllNewSubscribers(String input) {
//	    Optional<List<SubscriptionRequestEntity>> listOfAllNewSubscribers = Optional.ofNullable(subscriptionRepository.findAllSubscribersByInput(1, input));
//	    return listOfAllNewSubscribers.orElseThrow(() -> new FailedToGetAllSubscribersException("No new subscribers found in the system!")).stream().map(subscriptionEntityToDto).collect(Collectors.toList());
//	}
		
    public List<SubscriptionRequestEntity> findAllSubscribersByInput(int activationstatus, String input) {
    	List<SubscriptionRequestEntity> result = subscriptionRepository.findAllSubscribersByOrg(activationstatus, input);
        if (result.isEmpty()) {
            result = subscriptionRepository.findAllSubscribersByEmail(activationstatus, input);
        }
        return result;
    }
	
	@Override
	public List<SubscriptionRequest> getAllNewSubscribers(String input) {
		SubscriptionRepositoryAdapter subscriptionRepositoryAdapter = new SubscriptionRepositoryAdapter(subscriptionRepository);
		Optional<List<SubscriptionRequestEntity>> listOfAllNewSubscribers = Optional.ofNullable(subscriptionRepositoryAdapter.findAllSubscribersByInput(1, input));
		return listOfAllNewSubscribers.orElseThrow(() -> new FailedToGetAllSubscribersException("No new subscribers found in the system!")).stream().map(subscriptionEntityToDto).collect(Collectors.toList());
	}
	
	@Override
	public List<SubscriptionRequest> getAllActiveSubscribers(String input) {
		SubscriptionRepositoryAdapter subscriptionRepositoryAdapter = new SubscriptionRepositoryAdapter(subscriptionRepository);
		Optional<List<SubscriptionRequestEntity>> listOfAllActiveSubscribers = Optional.ofNullable(subscriptionRepositoryAdapter.findAllSubscribersByInput(2, input));
		return listOfAllActiveSubscribers.orElseThrow(() -> new FailedToGetAllSubscribersException("No active subscribers found in the system!")).stream().map(subscriptionEntityToDto).collect(Collectors.toList());
	}

	@Override
	public List<SubscriptionRequest> getAllSuspendedSubscribers(String input) {
		SubscriptionRepositoryAdapter subscriptionRepositoryAdapter = new SubscriptionRepositoryAdapter(subscriptionRepository);
		Optional<List<SubscriptionRequestEntity>> listOfAllSuspendedSubscribers = Optional.ofNullable(subscriptionRepositoryAdapter.findAllSubscribersByInput(3, input));
		return listOfAllSuspendedSubscribers.orElseThrow(() -> new FailedToGetAllSubscribersException("No suspended subscribers found in the system!")).stream().map(subscriptionEntityToDto).collect(Collectors.toList());
	}
	
   
//	@Override
//    public SubscriptionFor addNewSubscriberFor(String applicationName, String clientUrl, String sourceApp, String displayText, String iconExtension, MultipartFile icon) throws IOException {
//        SubscriptionForEntity subscription = new SubscriptionForEntity();
//        subscription.setApplicationName(applicationName);
//        subscription.setClientUrl(clientUrl);
//        subscription.setDisplayText(displayText);
//
//		if (icon != null) {
//			subscription.setIcon(icon.getBytes());
//			subscription.setIconExtension(FilenameUtils.getExtension(icon.getOriginalFilename()));
//		}
//
//        return repository.save(subscription);
//    }
//	
	@Override
	public List<PurchaseTokenDetails> getPurchaseTokenDetails() {
		Optional<List<PurchaseTokenDetailEntity>> listOfTokens = Optional.ofNullable(purchaseTokenDetailsRepository.findAll());
		return listOfTokens.orElseThrow(() -> new FailedToGetAllLicenseTermException("Token not purchased in the sysytem!")).stream().map(purchaseTokenEntityToDto).collect(Collectors.toList());

	}

	private Function<PurchaseTokenDetailEntity, PurchaseTokenDetails> purchaseTokenEntityToDto = entity -> {

		PurchaseTokenDetails dto = new PurchaseTokenDetails();

		BeanUtils.copyProperties(entity, dto);

		return dto;
	};

	private Function<PurchaseTokenDetails, PurchaseTokenDetailEntity> purchaseTokenDetaildtoToEntity = dto -> {

		PurchaseTokenDetailEntity entity = new PurchaseTokenDetailEntity();

		BeanUtils.copyProperties(dto, entity);

		return entity;
	};

	@Override
	public PurchaseTokenDetails addPurchaseTokenPort(PurchaseTokenDetails purchaseTokenDetails) {

		PurchaseTokenDetailEntity purchaseTokenDetailEntity = purchaseTokenDetaildtoToEntity
				.apply(purchaseTokenDetails);
		return addPurchaseTokenDetails(purchaseTokenDetailEntity, true);
	}

	private PurchaseTokenDetails addPurchaseTokenDetails(PurchaseTokenDetailEntity purchaseTokenDetailEntity,
			boolean notifySSO) {
		PurchaseTokenDetails tokenReponse;
		tokenReponse = purchaseTokenEntityToDto.apply(savePurchaseToken(purchaseTokenDetailEntity).orElseThrow(
				() -> new FailedToAddSubscriberException("Error while adding new subscriber in the system!")));

		notifySSOForPurchaseToken(tokenReponse);
		System.out.println("purchaseTokenDetail" + new Gson().toJson(tokenReponse));
		return tokenReponse;
	}

	private Optional<PurchaseTokenDetailEntity> savePurchaseToken(PurchaseTokenDetailEntity purchaseTokenDetailEntity) {

		return Optional.of(purchaseTokenDetailsRepository.save(purchaseTokenDetailEntity));
	}
	private void notifySSOForPurchaseToken(PurchaseTokenDetails purchaseTokenDetails) {
    try {
		if (purchaseTokenDetails.getIsActive())
		    ssoInteractor.execute(RelatisUtility.jsonConvertor(purchaseTokenDetails), "");
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}


