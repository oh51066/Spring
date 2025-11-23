package pl.edu.lab.spring_people.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pl.edu.lab.spring_people.model.Person;
import pl.edu.lab.spring_people.service.PersonService;

@Controller
@RequestMapping("/people")
public class WebPersonController {

    private final PersonService personService;

    public WebPersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping
    public String listPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people-list";
    }

    @GetMapping("/{index}")
    public String personDetails(@PathVariable int index, Model model) {
        Person person = personService.getPerson(index);
        if (person == null) {
            return "person-not-found";
        }
        model.addAttribute("person", person);
        model.addAttribute("index", index);
        return "person-details";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    @PostMapping
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}
