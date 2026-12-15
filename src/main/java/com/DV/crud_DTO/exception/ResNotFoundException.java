package com.DV.crud_DTO.exception;

public class ResNotFoundException  extends RuntimeException{


    // build business logic exception
    public ResNotFoundException(String message){
        super(message);
    }
}
