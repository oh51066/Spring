package pl.edu.lab.spring_people.service;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.web.context.WebApplicationContext;


import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import pl.edu.lab.spring_people.model.Person;

import java.util.ArrayList;
import java.util.List;

@Service
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class PersonService {

    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Nowak"));
    }

    public List<Person> getPeople() {
        return people;
    }

    public Person getPerson(int index) {
        if (index < 0 || index >= people.size()) {
            return null;
        }
        return people.get(index);
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public boolean setPerson(int index, Person person) {
        if (index < 0 || index >= people.size()) {
            return false;
        }
        people.set(index, person);
        return true;
    }

    public boolean removePerson(int index) {
        if (index < 0 || index >= people.size()) {
            return false;
        }
        people.remove(index);
        return true;
    }
}
