package com.example.bank.exceptions;

public class IdNotFoundException extends RuntimeException{
    public IdNotFoundException(String id){
        super("Person with id: " + id + " was not found");
    }
}
