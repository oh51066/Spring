package pl.edu.lab.spring_people.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.edu.lab.spring_people.model.Person;
import pl.edu.lab.spring_people.service.PersonService;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class RestPersonController {

    private final PersonService personService;

    public RestPersonController(PersonService personService) {
        this.personService = personService;
    }

    // GET /api/people
    @GetMapping
    public List<Person> getPeople() {
        return personService.getPeople();
    }

    // GET /api/people/{index}
    @GetMapping("/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index) {
        Person person = personService.getPerson(index);
        if (person == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(person);
    }

    // POST /api/people
    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        personService.addPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(person);
    }

    // PUT /api/people/{index}
    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index, @RequestBody Person person) {
        boolean updated = personService.setPerson(index, person);
        if (!updated) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(person);
    }

    // DELETE /api/people/{index}
    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deletePerson(@PathVariable int index) {
        boolean removed = personService.removePerson(index);
        if (!removed) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
