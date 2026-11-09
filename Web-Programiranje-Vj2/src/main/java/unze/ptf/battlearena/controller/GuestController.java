package unze.ptf.battlearena.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import unze.ptf.battlearena.model.Guest;


@Controller
@RequestMapping("/api/guests")
public class GuestController {
    private GuestController service;

    //private final GuestRepository guestRepository;

    @GetMapping
    public String showAll(Model model) {
        model.addAttribute("guests", service.findAll());
        return "guests";
    }

    private Object findAll() {
        return null;
    }

    @GetMapping("/{id}")
    public Guest findById(@PathVariable Long id) {;
        return service.findById(id);
    }

    @PostMapping
    public Guest save(@RequestBody Guest c) {
        return service.save(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
