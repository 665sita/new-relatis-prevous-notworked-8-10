package com.relatis.admin.domain.customExceptions;

public class FailedToGetAllSubscriptionForException extends RuntimeException{

    private String message;

    public FailedToGetAllSubscriptionForException(String message) {
        super(message);
        this.message = message;

    }

    public FailedToGetAllSubscriptionForException() {
    }
}
