package unze.ptf.battlearena.model;

import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private Long id;
    private String name;
    private String address; //adresa hotela
    private int rating;  // broj zvjezdica
    private String contact; //kontakt, broj telefona
    private String website; //web stranica


    private List<Room> rooms = new ArrayList<>();

    public Hotel(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public List<Room> getTools() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public Hotel(Long id, String name, String address, int rating, String contact, String website ) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.rating = rating;
        this.contact = contact;
        this.website = website;
    }

    }

