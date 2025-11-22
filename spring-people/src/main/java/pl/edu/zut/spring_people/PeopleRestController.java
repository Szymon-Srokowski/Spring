package pl.edu.zut.spring_people;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PeopleRestController {

    private final PersonService personService;

    public PeopleRestController(PersonService personService) {
        this.personService = personService;
    }

  
    @GetMapping
    public List<Person> getPeople() {
        return personService.getPeople();
    }


    @GetMapping("/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index) {
        Person person = personService.getPerson(index);
        if (person == null) {
            return ResponseEntity.notFound().build(); 
        }
        return ResponseEntity.ok(person); 
    }


    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        personService.addPerson(person);
        return new ResponseEntity<>(person, HttpStatus.CREATED); 
    }

    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index, @RequestBody Person person) {
        Person existing = personService.getPerson(index);
        if (existing == null) {
            return ResponseEntity.notFound().build(); 
        }
        personService.setPerson(index, person);
        return ResponseEntity.ok(person); 
    }

    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deletePerson(@PathVariable int index) {
        Person existing = personService.getPerson(index);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        personService.removePerson(index);
        return ResponseEntity.noContent().build(); 
    }
}
