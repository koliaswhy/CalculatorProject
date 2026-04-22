package engine.core;

import java.util.ArrayList;
import java.util.List;
import engine.model.room;

public class Player {
    private room currentRoom; // Η τρέχουσα τοποθεσία
    private List<item> inventory; // Τα αντικείμενα που κουβαλάει

    public Player(room startingRoom) {
        this.currentRoom = startingRoom;
        this.inventory = new ArrayList<>();
    }

    public room getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(room room) {
        this.currentRoom = room;
    }

    public List<item> getInventory() {
        return inventory;
    }

    // Μέθοδος για προσθήκη αντικειμένου στο inventory [cite: 39, 48]
    public void addItem(item item) {
        inventory.add(item);
    }

    // Μέθοδος για αφαίρεση αντικειμένου (π.χ. αν το χρησιμοποιήσει)
    public void removeItem(item item) {
        inventory.remove(item);
    }
}
