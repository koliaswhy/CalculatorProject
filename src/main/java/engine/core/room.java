package engine.core;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class room {
    private String id; // Ένα μοναδικό αναγνωριστικό (π.χ. "room1")
    private String description; // Η περιγραφή που θα βλέπει ο παίκτης
    private Map<String, room> exits; // Οι συνδέσεις με άλλους χώρους
    private List<item> items; // Τα αντικείμενα που υπάρχουν στο δωμάτιο

    public room(String id, String description) {
        this.id = id;
        this.description = description;
        this.exits = new HashMap<>();
        this.items = new ArrayList<>();
    }

    // Μέθοδος για να προσθέτουμε έξοδο δυναμικά (θα την καλεί ο Loader)
    public void setExit(String direction, room neighbor) {
        exits.put(direction.toLowerCase(), neighbor);
    }

    // Επιστρέφει το δωμάτιο που βρίσκεται σε μια κατεύθυνση
    public room getExit(String direction) {
        return exits.get(direction.toLowerCase());
    }

    public String getDescription() {
        return description;
    }

    public String getId() {
        return id;
    }

    // Μέθοδος για να παίρνουμε τη λίστα αντικειμένων
    public List<item> getItems() {
        return items;
    }
}
