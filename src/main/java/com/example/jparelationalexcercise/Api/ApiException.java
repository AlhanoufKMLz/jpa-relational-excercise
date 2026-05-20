package com.example.jparelationalexcercise.Api;

public class ApiException extends RuntimeException{
    public ApiException(String message){
        super(message);
    }
}
