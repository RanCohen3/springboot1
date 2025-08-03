package com.example.bank;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import javax.swing.plaf.metal.MetalBorders;
import java.util.List;

@Service
public class HapWebClientService {
    private final WebClient webClient;
    private final String url = "http://localhost:8080";

    public HapWebClientService(WebClient webClient){
        this.webClient = webClient;
    }

    public Person getByIdWebClient(String id){
        Person person = webClient.get().
                uri(url + "/bank/get-person/{id}", id)
                .retrieve()
                .bodyToMono(Person.class)
                .block();
        return person;
    }

    public List<Person> getAllWebClient(){
        List<Person> clients = webClient.get()
                .uri(url + "/bank/get-all-persons")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Person>>() {})
                .block();

        return clients;
    }

    public Flux<Person> getFluxAll(){
        Flux<Person> personFlux= webClient.get()
                .uri(url + "/bank/get-all-persons")
                .retrieve()
                .bodyToFlux(new ParameterizedTypeReference<Person>() {});

        return personFlux;
    }
}
