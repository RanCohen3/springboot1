package com.example.bank;

import com.example.bank.exceptions.IdNotFoundException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class HapService {
    private final RestTemplate restTemplate;
    private final String url = "http://localhost:8080";

    public HapService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    public Person getById(String id){
        String localUrl = url + "/bank/get-person/" + id;
        try {
            ResponseEntity<Person> response = restTemplate.exchange(localUrl,
                    HttpMethod.GET,
                    null,
                    Person.class);
            Person person = response.getBody();
            return person;
        } catch (HttpClientErrorException.NotFound exception){
            throw new IdNotFoundException(id);
        }
    }

    public List<Person> getAll(){
        String localUrl = url + "/bank/get-all-persons";
        try {
            ResponseEntity<List<Person>> response = restTemplate.exchange(
                    localUrl,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<Person>>() {}
            );

            return response.getBody();
        } catch (HttpClientErrorException exception){
            throw new RuntimeException("Client error");
        }
    }

    public Map<String, String> getNames(){
        String localUrl = url + "/bank/get-all-persons";
        try{
            ResponseEntity<List<Person>> response = restTemplate.exchange(localUrl,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<Person>>(){});
            List<Person> all = response.getBody();
            Map<String, String> names = new HashMap<>();
            for (Person person: all){
                names.put(person.getId(), person.getName());
            }
            return names;
        } catch (HttpClientErrorException exception){
            throw new RuntimeException("Client error");
        }
    }

    public List<String> getNamesUpper(){
        String localUrl = url + "/bank/get-all-persons";
        try {
            ResponseEntity<List<Person>> response = restTemplate.exchange(
                    localUrl,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<Person>>() {}
            );
            List<Person> all = response.getBody();
            List<String> upperList = new ArrayList<>();

            for (Person person: all) {
                upperList.add(person.getName().toUpperCase());
            }
            return upperList;
        } catch (HttpClientErrorException exception){
            throw new RuntimeException("This");
        }
    }
}
