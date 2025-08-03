package com.example.bank;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Helpers {
    public static List<Person> getPeopleAboveAvgWeight(List<Person> people){
        List<Person> aboveAvg = new ArrayList<>();
        int totalWeight = 0;
        for (Person person: people){
            totalWeight = totalWeight + person.getWeight();
        }

        float avgWeight = (float) (totalWeight/people.size());

        for (Person person: people){
            if (person.getWeight() > avgWeight){
                aboveAvg.add(person);
            }
        }

        return aboveAvg;
    }

    public static List<Person> getFromCountry(String country, List<Person> people){
        List<Person> fromCountry = new ArrayList<>();

        for (Person person: people){
            if (person.getAddress().getState().equals(country)){
                fromCountry.add(person);
            }
        }

        return fromCountry;
    }

}
