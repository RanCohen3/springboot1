package com.example.client;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class BankPersonController {
    private final BankPersonService bankPersonService;

    public BankPersonController(BankPersonService bankPersonService){
        this.bankPersonService = bankPersonService;
    }

    @PostMapping("/bank/add-person")
    public ResponseEntity<Person> addPerson(@RequestBody Person person){
        Person newPerson = bankPersonService.addPerson(person);
        URI location = URI.create("/bank/add-person/" + person.getId());
        return ResponseEntity.created(location).body(person);
    }

    @GetMapping("/bank/get-person/{id}")
    public ResponseEntity<Person> getPersonById(@PathVariable String id){
        Person person = bankPersonService.getPersonById(id);
        return ResponseEntity.ok(person);
    }

    @GetMapping("/bank/get-all-persons")
    public ResponseEntity<List<Person>> getAllPersons(){
        List<Person> clientList = bankPersonService.getAllPersons();
        return ResponseEntity.ok(clientList);
    }

    @PutMapping("/bank/update-person/{id}")
    public ResponseEntity<Person> updatePerson(@PathVariable String id, @RequestBody Person updatedPerson){
        Person person = bankPersonService.updatePerson(id, updatedPerson);
        return ResponseEntity.ok(person);
    }

    @DeleteMapping("/bank/delete/{id}")
    public ResponseEntity<Person> removePersonById(@PathVariable String id){
        Person deletedPerson = bankPersonService.removePersonById(id);
        return ResponseEntity.ok(deletedPerson);
    }

    @GetMapping("/bank/get-by/{name}/{age}")
    public ResponseEntity<Person> getByNameAndAge(@PathVariable String name, @PathVariable int age){
        Person person = bankPersonService.getByNameAndAge(name, age);
        return ResponseEntity.ok(person);
    }

}
