package com.ecom.app.exception;

public class APIException extends RuntimeException{

    private static final long serialversionId=1L;

    public APIException() {
    }

    public APIException(String message) {
        super(message);
    }


}
