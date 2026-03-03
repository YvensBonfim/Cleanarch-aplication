package br.com.cleanarch.person_api.Core.exceptions;

public class BusinessException extends RuntimeException {
    
    public BusinessException(String message){
        super(message);
    }
}
