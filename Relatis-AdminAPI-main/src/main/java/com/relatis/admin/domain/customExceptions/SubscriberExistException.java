package com.relatis.admin.domain.customExceptions;

/**
 * This class is responsible for validating the subscriber.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */
public class SubscriberExistException extends RuntimeException {
    private String message;

    public SubscriberExistException(String message) {
        // calling the constructor of parent Exception
        super(message);
        this.message = message;
    }

    public SubscriberExistException() {
    }
}
