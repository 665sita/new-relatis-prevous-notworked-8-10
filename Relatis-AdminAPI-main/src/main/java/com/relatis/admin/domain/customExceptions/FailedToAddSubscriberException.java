package com.relatis.admin.domain.customExceptions;

/**
 * This class is responsible for handling the FailedToAddSubscriberException.
 *
 * @Author: Karthiraj Moorthy
 * @Since:2021
 * @Version 0.1V
 */
public class FailedToAddSubscriberException extends RuntimeException {
    private String message;

    public FailedToAddSubscriberException(String message) {
        // calling the constructor of parent Exception
        super(message);
        this.message = message;
    }

    public FailedToAddSubscriberException() {
    }
}
