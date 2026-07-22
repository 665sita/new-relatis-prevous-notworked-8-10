package com.relatis.admin.domain.model;

public class ApiResponse<T> {

    private int statusCode;
    private String referenceAPI;
    private SuccessWrapper<T> success;
    private FailureWrapper failure;

    public static <T> ApiResponse<T> ofSuccess(int statusCode, String referenceAPI, T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setStatusCode(statusCode);
        response.setReferenceAPI(referenceAPI);
        SuccessWrapper<T> success = new SuccessWrapper<>();
        success.setResult(data);
        response.setSuccess(success);
        response.setFailure(new FailureWrapper(""));
        return response;
    }

    public static <T> ApiResponse<T> ofFailure(int statusCode, String referenceAPI, String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setStatusCode(statusCode);
        response.setReferenceAPI(referenceAPI);
        response.setSuccess(null);
        response.setFailure(new FailureWrapper(message));
        return response;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getReferenceAPI() {
        return referenceAPI;
    }

    public void setReferenceAPI(String referenceAPI) {
        this.referenceAPI = referenceAPI;
    }

    public SuccessWrapper<T> getSuccess() {
        return success;
    }

    public void setSuccess(SuccessWrapper<T> success) {
        this.success = success;
    }

    public FailureWrapper getFailure() {
        return failure;
    }

    public void setFailure(FailureWrapper failure) {
        this.failure = failure;
    }

    public static class SuccessWrapper<T> {
        private T result;

        public T getResult() {
            return result;
        }

        public void setResult(T result) {
            this.result = result;
        }
    }

    public static class FailureWrapper {
        private String message;

        public FailureWrapper() {
        }

        public FailureWrapper(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
