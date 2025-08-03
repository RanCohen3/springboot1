package com.example.client.exceptions;

public class NoClientsException extends RuntimeException{
    public NoClientsException(){
        super("No clients exists in the system");
    }
}
