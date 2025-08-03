package com.example.client;

import com.example.client.exceptions.IdAlreadyExistsException;
import com.example.client.exceptions.NoClientsException;
import com.example.client.exceptions.PersonNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BankPersonService {
    private final PersonRepository personRepository;

    public BankPersonService(PersonRepository personRepository){
        this.personRepository = personRepository;
    }

//addPerson
    public Person addPerson(Person person){
        if (personRepository.existsById(person.getId())){
            throw new IdAlreadyExistsException(person.getId());
        }
        return personRepository.insert(person);
    }

    //    getPersonById
    public Person getPersonById(String id){
        Optional<Person> person = personRepository.findById(id);

        if (person.isPresent()){
            return person.get();
        } else {
            throw new PersonNotFoundException(id);
        }
    }

    public List<Person> getAllPersons(){
        List<Person> pList = personRepository.findAll();

        if (!pList.isEmpty()){
            return pList;
        } else {
            throw new NoClientsException();
        }
    }

    public Person updatePerson(String id, Person updatedPerson){
        Person savedPerson = getPersonById(id);

        savedPerson.setName(updatedPerson.getName());
        savedPerson.setAge(updatedPerson.getAge());
        savedPerson.setAddress(updatedPerson.getAddress());

        return personRepository.save(savedPerson);
    }

    public Person removePersonById(String id){
        Person personToDelete = getPersonById(id);
        personRepository.deleteById(id);
//        log.info("d")
        return personToDelete;
    }

    public Person getByNameAndAge(String name, int age){
        Optional<Person> optionalPerson = personRepository.findByNameAndAge(name, age);

        if (optionalPerson.isPresent()){
            return optionalPerson.get();
        } else {
            throw new PersonNotFoundException(name, age);
        }
    }
}
