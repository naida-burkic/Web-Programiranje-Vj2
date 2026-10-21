package unze.ptf.battlearena.model;
import java.util.ArrayList;
import java.util.List;
public class Room {
    private Long id;
    private int roomnumber;
    private String roomtype; //jednokrevetna/dvokrevetna
    private int floor;  // sprat sobe
    private boolean terrace; //terasa ima ili ne
    private boolean petfriendly; //dozvoljeni ljubuimci ili ne

    public Room(Long id, int roomnumber, String roomtype, int floor, boolean terrace, boolean petfriendly) {
        this.id = id;
        this.roomnumber = roomnumber;
        this.roomtype = roomtype;
        this.floor = floor;
        this.terrace = terrace;
        this.petfriendly = petfriendly;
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
}
