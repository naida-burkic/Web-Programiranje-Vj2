package unze.ptf.battlearena.data;

import org.springframework.stereotype.Component;
import unze.ptf.battlearena.model.Hotel;
import unze.ptf.battlearena.model.Room;

import java.util.*;

@Component
public class HotelData {

    private final Map<Long, Hotel> hotel = new LinkedHashMap<>();
    private final Map<Long, Room> room = new LinkedHashMap<>();
    private long hotelSeq = 1;
    private long roomSeq = 1;

    public HotelData() {
        // seed rooms (dodali smo null za hotel, ili možeš proslijediti hotel kasnije)
        saveRoom(new Room(null, 101, "Jednokrevetna", 1, false, true, null));
        saveRoom(new Room(null, 102, "Dvokrevetna", 2, true, true, null));
        saveRoom(new Room(null, 103, "Jednokrevetna", 3, true, false, null));
        saveRoom(new Room(null, 104, "Jednokrevetna", 1, false, false, null));
        saveRoom(new Room(null, 105, "Dvokrevetna", 2, true, true, null));

        // seed hotel
        saveHotel(new Hotel(null, "Zlatna Kruna", "Mese Selimovica 6", 5, "0603364987", "www.zlatnakruna.ba"));
        saveHotel(new Hotel(null, "Arabian Palace", "1 Vrbanja", 5, "062232938", "www.arabianpalace.com"));
    }

    public List<Hotel> findAllHotels() {
        return new ArrayList<>(hotel.values());
    }

    public Hotel findHotels(Long id) {
        return hotel.get(id);
    }

    public Hotel saveHotel(Hotel c) {
        if (c.getId() == null) c.setId(hotelSeq++);
        hotel.put(c.getId(), c);
        return c;
    }

    public List<Room> findAllRooms() {
        return new ArrayList<>(room.values());
    }

    public Room findRoom(Long id) {
        return room.get(id);
    }

    public Room saveRoom(Room t) {
        if (t.getId() == null) t.setId(roomSeq++);
        room.put(t.getId(), t);
        return t;
    }
}