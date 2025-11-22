package pl.edu.zut.spring_people;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PeopleController {

    private final PersonService personService;

    public PeopleController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/people")
    public String listPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people";
    }

    @GetMapping("/people/{index}")
    public String showPerson(@PathVariable int index, Model model) {
        Person person = personService.getPerson(index);
        if (person == null) {
            return "person-not-found"; 
        }
        model.addAttribute("person", person);
        model.addAttribute("index", index);
        return "person";
    }

    @GetMapping("/people/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    @PostMapping("/people/add")
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}
