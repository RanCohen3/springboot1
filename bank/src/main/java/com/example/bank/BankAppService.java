package com.example.bank;

import com.example.bank.exceptions.IdNotFoundException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

import static com.example.bank.Helpers.getFromCountry;
import static com.example.bank.Helpers.getPeopleAboveAvgWeight;

@Service
public class BankAppService {
    private final RestTemplate restTemplate;
    private final String url = "http://localhost:8080";

    public BankAppService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    public Person fetchPersonById(String id){
        String localUrl = url + "/bank/get-person/" + id;
//        Person person = restTemplate.getForObject(localUrl, Person.class);
        try {
            ResponseEntity<Person> response = restTemplate.exchange(localUrl,
                    HttpMethod.GET,
                    null,
                    Person.class);
            return response.getBody();
        } catch (HttpClientErrorException.NotFound exception){
            throw new IdNotFoundException(id);
        } catch (HttpServerErrorException exception){
            throw new RuntimeException("Server issue");
        }
    }

    public List<Person> getAllClients(){
        String localUrl = url + "/bank/get-all-persons";
        ResponseEntity<List<Person>> response = restTemplate.exchange(localUrl,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Person>>() {}
        );
        List<Person> all = response.getBody();

        return all;
    }

    public List<Person> fetchClientsWithNameStartWIthAOrK(){
        List<Person> allClients = getAllClients();
        List<Person> filtered = new ArrayList<>();

        for (Person person: allClients){
            if (person.getName().startsWith("A") || person.getName().startsWith("K")){
                filtered.add(person);
            }
        }

        return filtered;
    }

    public List<Person> fetchIsraeliAboveAvgWeight(){
//        get all people
        List<Person> allClients = getAllClients();
        List<Person> aboveAvgWeight = new ArrayList<>();
//        filter above avg
        aboveAvgWeight = getPeopleAboveAvgWeight(allClients);
//        filter from Israel
        return getFromCountry("Israel", aboveAvgWeight);
    }

    public List<Person> fetchFemales(){
        String localUrl = url + "/bank/get-all-persons";
        List<Person> females = new ArrayList<>();
        ResponseEntity<List<Person>> response = restTemplate.exchange(localUrl,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Person>>() {}
        );

        List<Person> allPeople = response.getBody();

        for (Person person: allPeople){
            if (person.getGender().equals("female")){
                females.add(person);
            }
        }

        return females;
    }

}
