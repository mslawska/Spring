package pl.edu.zut.wi.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PeopleController {

    private final PeopleService peopleService;

    @Autowired
    public PeopleController(PeopleService peopleService) {
        this.peopleService = peopleService;
    }


    @GetMapping("/people")
    public String people(Model model) {
        model.addAttribute("people", peopleService.getPeople());
        return "people";
    }


    @GetMapping("/people/{index}")
    public String person(@PathVariable int index, Model model) {
        Person person = peopleService.getPerson(index);
        model.addAttribute("person", person);
        model.addAttribute("index", index);
        return "person";
    }


    @GetMapping("/add")
    public String add(Model model) {
        Person person = new Person("", "");
        model.addAttribute("person", person);
        return "edit";   
    }


    @PostMapping("/save")
    public String save(Person person) {
        peopleService.addPerson(person);
        return "redirect:/people";
    }

}
