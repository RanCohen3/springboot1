package com.example.bank;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BankAppController {
    private final BankAppService bankAppService;

    public BankAppController(BankAppService bankAppService){

        this.bankAppService = bankAppService;
    }

    @GetMapping("/bank-app/get-by/{id}")
    public ResponseEntity<Person> fetchPersonById(@PathVariable String id){
        Person fetched = bankAppService.fetchPersonById(id);
        return ResponseEntity.ok(fetched);
    }

    @GetMapping("/bank-app/all-people")
    public ResponseEntity<List<Person>> getAllClients(){
        List<Person> allClients = bankAppService.getAllClients();
        return ResponseEntity.ok(allClients);
    }

    @GetMapping("/bank-app/clients/name-a-or-k")
    public ResponseEntity<List<Person>> fetchClientsWithNameStartWIthAOrK(){
        List<Person> fetchedList = bankAppService.fetchClientsWithNameStartWIthAOrK();
        return ResponseEntity.ok(fetchedList);
    }

    @GetMapping("/bank-app/clients/israel-weight-above-avg")
    public ResponseEntity<List<Person>> fetchIsraeliAboveAvgWeight(){
        List<Person> aboveAvg = bankAppService.fetchIsraeliAboveAvgWeight();
        return ResponseEntity.ok(aboveAvg);
    }


    @GetMapping("/bank-app/get-all-females")
    public ResponseEntity<List<Person>> fetchFemales(){
        List<Person> females = bankAppService.fetchFemales();
        return ResponseEntity.ok(females);
    }
}
