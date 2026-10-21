package unze.ptf.battlearena.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import unze.ptf.battlearena.data.HotelData;
import unze.ptf.battlearena.service.HotelService;

@Controller
public class HotelController {

    private final HotelData data;

    private final HotelService hotelService;

    public HotelController(HotelData data, HotelService hotelService) {
        this.data = data;
        this.hotelService = hotelService;
    }


    //mapiranja koja vode do template stranica

    @GetMapping("/")
    public String home() {
        return "redirect:/hotel";
    }

    @GetMapping("/hotel")
    public String hotel(Model model) {
        model.addAttribute("hotel", data.findAllHotels());
        return "hotel";
    }

    @GetMapping("/room")
    public String room(Model model) {
        model.addAttribute("room", data.findAllRooms());
        model.addAttribute("hotel", data.findAllHotels());
        return "room";
    }
    @GetMapping("/reservation")
    public String reservation(Model model,
                         @RequestParam(required = false) Long characterId,
                         @RequestParam(required = false, defaultValue = "1") int level) {
        model.addAttribute("hotels", data.findAllHotels());
        model.addAttribute("selectedId", characterId);
        return "reservation";
    }

}
