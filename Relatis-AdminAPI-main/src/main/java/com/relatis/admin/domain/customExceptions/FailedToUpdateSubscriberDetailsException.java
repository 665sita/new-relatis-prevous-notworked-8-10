package com.relatis.admin.domain.customExceptions;

/**
 * This class is responsible for handling the FailedToUpdateSubscriberDetailsException.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */
public class FailedToUpdateSubscriberDetailsException extends RuntimeException {
    private String message;

    public FailedToUpdateSubscriberDetailsException(String message) {
        // calling the constructor of parent Exception
        super(message);
        this.message = message;

    }

    public FailedToUpdateSubscriberDetailsException() {
    }
}
