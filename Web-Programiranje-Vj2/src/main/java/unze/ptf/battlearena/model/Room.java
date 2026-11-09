package unze.ptf.battlearena.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int roomnumber;
    private String roomtype; // jednokrevetna/dvokrevetna
    private int floor;  // sprat sobe
    private boolean terrace; // terasa ima ili ne
    private boolean petfriendly; // dozvoljeni ljubimci ili ne

    // Veza sa hotelom: Više soba pripada jednom hotelu (@ManyToOne)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id")
    @JsonIgnoreProperties("rooms")
    private Hotel hotel;

    public Room() {
    }

    public Room(Long id, int roomnumber, String roomtype, int floor, boolean terrace, boolean petfriendly, Hotel hotel) {
        this.id = id;
        this.roomnumber = roomnumber;
        this.roomtype = roomtype;
        this.floor = floor;
        this.terrace = terrace;
        this.petfriendly = petfriendly;
        this.hotel = hotel;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getRoomnumber() {
        return roomnumber;
    }

    public void setRoomnumber(int roomnumber) {
        this.roomnumber = roomnumber;
    }

    public String getRoomtype() {
        return roomtype;
    }

    public void setRoomtype(String roomtype) {
        this.roomtype = roomtype;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public boolean isTerrace() {
        return terrace;
    }

    public void setTerrace(boolean terrace) {
        this.terrace = terrace;
    }

    public boolean isPetfriendly() {
        return petfriendly;
    }

    public void setPetfriendly(boolean petfriendly) {
        this.petfriendly = petfriendly;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }
}