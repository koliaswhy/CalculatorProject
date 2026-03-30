package engine.core;

import engine.model.Room;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Η κλάση World αντιπροσωπεύει τον κόσμο του παιχνιδιού.
 * Αποθηκεύει όλα τα δωμάτια και παρακολουθεί πού βρίσκεται ο παίκτης.
 */
public class World {
    // Map για γρήγορη εύρεση δωματίου με βάση το ID του
    private Map<String, Room> rooms = new HashMap<>();

    // Το δωμάτιο στο οποίο βρίσκεται ο παίκτης αυτή τη στιγμή
    private Room currentRoom;

    public World(List<Room> roomList) {
        // Γεμίζουμε το Map με τα δωμάτια που φορτώθηκαν από το JSON
        for (Room r : roomList) {
            rooms.put(r.getId(), r);
        }

        // Θέτουμε ως αρχικό δωμάτιο το πρώτο της λίστας
        if (!roomList.isEmpty()) {
            this.currentRoom = roomList.get(0);
        }
    }

    // Επιστρέφει το τρέχον δωμάτιο (χρησιμοποιείται από GoCommand & LookCommand)
    public Room getCurrentRoom() {
        return currentRoom;
    }

    // Αλλάζει την τοποθεσία του παίκτη
    public void setCurrentRoom(Room room) {
        this.currentRoom = room;
    }

    // Βρίσκει ένα δωμάτιο με βάση το ID (π.χ. "room2")
    public Room getRoomById(String id) {
        return rooms.get(id);
    }
}
