package com.example.client.exceptions;

public class PersonNotFoundException extends RuntimeException{
    public PersonNotFoundException(String id){
        super("Person with id: " + id + " does not exists in the system");
    }
    public PersonNotFoundException(String name, int age){
        super("Person with name: " + name + " and age: " + age
                + " does not exists in the system");
    }
}
