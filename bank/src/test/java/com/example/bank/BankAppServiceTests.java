package com.example.bank;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class BankAppServiceTests {
    @Test
    public void testGetByID(){
        RestTemplate restTemplate = mock(RestTemplate.class);
        HapService hapService = new HapService(restTemplate);

        Person person = new Person();
        person.setId("1111");
        person.setName("Ran");

        String url = "http://localhost:8080/bank/get-person/" + person.getId();


        when(restTemplate.exchange(url,
                HttpMethod.GET, null,
                Person.class)).thenReturn(ResponseEntity.ok(person));

        Person fetch = hapService.getById(person.getId());

        assertEquals(fetch.getId(), "1111");
        verify(restTemplate, times(1)).exchange(url,
                HttpMethod.GET, null,
                Person.class);
    }


}
