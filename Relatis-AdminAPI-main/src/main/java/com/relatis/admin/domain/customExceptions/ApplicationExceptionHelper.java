package com.relatis.admin.domain.customExceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * All the custom exceptions will be handled here.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */
@ControllerAdvice
public class ApplicationExceptionHelper {

    private static final Logger logger = LoggerFactory.getLogger(ApplicationExceptionHelper.class);

    @ExceptionHandler(value = {InvalidInputException.class})
    public ResponseEntity<Object> handleInvalidInputException(InvalidInputException ex) {
        logger.error("Invalid Input Exception: :{}", ex.getMessage());
        return new ResponseEntity<Object>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value = {FailedToAddSubscriberException.class})
    public ResponseEntity<Object> handleAddNewSubscriberException(FailedToAddSubscriberException ex) {
        logger.error("Failed to add new subscriber in the system: :{}", ex.getMessage());
        return new ResponseEntity<Object>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value = {FailedToGetAllSubscribersException.class})
    public ResponseEntity<Object> handleGetAllSubscribersException(FailedToGetAllSubscribersException ex) {
        logger.error("Failed to get all subscriber details: :{}", ex.getMessage());
        return new ResponseEntity<Object>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value = {FailedToUpdateSubscriberDetailsException.class})
    public ResponseEntity<Object> handleUpdateSubscriberDetailException(FailedToUpdateSubscriberDetailsException ex) {
        logger.error("Failed to update subscriber details in the system: :{}", ex.getMessage());
        return new ResponseEntity<Object>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value = {SubscriberExistException.class})
    public ResponseEntity<Object> handleSubscriberExistException(SubscriberExistException ex) {
        logger.error("Invalid Input Exception: :{}", ex.getMessage());
        return new ResponseEntity<Object>(ex.getMessage(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(value = {Exception.class})
    public ResponseEntity<Object> handleException(Exception ex) {
    	ex.printStackTrace();
        logger.error("Exception: :{}", ex.getMessage());
        return new ResponseEntity<Object>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(value = {FailedToValidateSSOToken.class})
    public ResponseEntity<Object> handleFailedToValidateSSOTokenException(FailedToValidateSSOToken ex) {
        logger.error("FailedToValidateSSOToken: :{}", ex.getMessage());
        return new ResponseEntity<Object>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(value = {InvalidSSOTokenException.class})
    public ResponseEntity<Object> handleInvalidSSOTokenException(InvalidSSOTokenException ex) {
        logger.error("InvalidSSOTokenException: :{}", ex.getMessage());
        return new ResponseEntity<Object>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
    
    
    @ExceptionHandler(value = {FailedToGetApplicationUserException.class})
    public ResponseEntity<Object> handleFailedToGetApplicationUserException(FailedToGetApplicationUserException ex) {
        logger.error("FailedToGetApplicationUserException: :{}", ex.getMessage());
        return new ResponseEntity<Object>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
