package com.example.client;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class TestBankPersonService {
    @Test
    public void testAddNewPerson(){
        Person newPerson = new Person();
        newPerson.setId("1111");
        newPerson.setName("Ran");

        //        Mock repository
        PersonRepository personRepository;
        BankPersonService bankPersonService;

        //        Inject it
        personRepository = mock(PersonRepository.class);
        bankPersonService = new BankPersonService(personRepository);

        //        mock behavior
        when(personRepository.insert(newPerson)).thenReturn(newPerson);
//        Act on service
        Person added = bankPersonService.addPerson(newPerson);
//        assert
        assertEquals(newPerson.getId(), added.getId());
        assertEquals(newPerson.getName(), added.getName());
        verify(personRepository).insert(newPerson);
    }

    @Test
    public void testGetPerson(){
        Person person = new Person();
        person.setId("1212");
        person.setName("Lior");
        person.setAge(34);


        //        Mock repo
        PersonRepository personRepository = mock(PersonRepository.class);
        BankPersonService bankPersonService = new BankPersonService(personRepository);
//        Inject repo

//        mock behavior
        when(personRepository.findById(person.getId())).thenReturn(Optional.of(person));

//        act on service
        Person fetchedPerson = bankPersonService.getPersonById(person.getId());

//        assert

        assertEquals(fetchedPerson.getId(), person.getId());
        assertEquals(fetchedPerson.getName(), person.getName());
        assertEquals(fetchedPerson.getAge(), person.getAge());
        verify(personRepository, times(1)).findById(person.getId());
    }

    @Test
    public void testAllPersons(){

        Person person1 = new Person();
        person1.setId("1111");
        person1.setName("Ran");
        person1.setAge(34);

        Person person2 = new Person();
        person2.setId("2222");
        person2.setName("Inbar");
        person2.setAge(35);

        List<Person> peeps = new ArrayList<>();
        peeps.add(person1);
        peeps.add(person2);

        //        Mock repo
        PersonRepository personRepository = mock(PersonRepository.class);
//        inject
        BankPersonService bankPersonService = new BankPersonService(personRepository);
//        mock behavior
        when(personRepository.findAll()).thenReturn(peeps);

//        act
        List<Person> newList = bankPersonService.getAllPersons();

        assertEquals(peeps.size(), newList.size());
        assertEquals(2, newList.size());
        assertEquals(person1.getId(), newList.get(0).getId());
        assertEquals(person2.getId(), newList.get(1).getId());
        assertEquals(person1.getName(), newList.get(0).getName());
        assertEquals(person2.getName(), newList.get(1).getName());
        verify(personRepository, times(1)).findAll();
    }
}
