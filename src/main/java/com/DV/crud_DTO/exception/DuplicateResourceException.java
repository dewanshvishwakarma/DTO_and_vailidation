package com.DV.crud_DTO.exception;

public class DuplicateResourceException extends RuntimeException{

    public DuplicateResourceException(String mess){
        super(mess);
    }
}
