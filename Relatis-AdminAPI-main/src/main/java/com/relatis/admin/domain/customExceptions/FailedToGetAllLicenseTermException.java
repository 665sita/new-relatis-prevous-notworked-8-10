package com.relatis.admin.domain.customExceptions;

public class FailedToGetAllLicenseTermException extends RuntimeException{

    private String message;

    public FailedToGetAllLicenseTermException(String message) {
        super(message);
        this.message = message;

    }

    public FailedToGetAllLicenseTermException() {
    }
}
