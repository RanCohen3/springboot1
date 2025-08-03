package com.example.client.exceptions;

public class IdAlreadyExistsException extends RuntimeException{
    public IdAlreadyExistsException(String id){

        super("Person with Id: " + id + " already exists in the system");
    }
}
