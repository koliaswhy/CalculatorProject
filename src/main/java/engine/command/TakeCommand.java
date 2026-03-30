package engine.command;

import engine.core.World;
import engine.model.Room;
import java.util.List;

public class TakeCommand implements Command {

    @Override
    public String execute(World world, String[] args) {
        // 1. Έλεγχος αν ο χρήστης είπε τι θέλει να πάρει (π.χ. "take sword")
        if (args.length == 0) {
            return "Τι θέλεις να πάρεις;";
        }

        String itemToTake = args[0].toLowerCase();
        Room currentRoom = world.getCurrentRoom();
        List<String> itemsInRoom = currentRoom.getItems();

        // 2. Έλεγχος αν το αντικείμενο υπάρχει στο δωμάτιο
        if (itemsInRoom == null || itemsInRoom.isEmpty()) {
            return "Δεν υπάρχει τίποτα εδώ για να πάρεις.";
        }

        // 3. Αναζήτηση και αφαίρεση
        for (String itemId : itemsInRoom) {
            if (itemId.toLowerCase().equals(itemToTake)) {
                itemsInRoom.remove(itemId);
                // Εδώ στο μέλλον θα προσθέτουμε το item στο Inventory του Player
                return "Πήρες το αντικείμενο: " + itemId;
            }
        }

        return "Δεν υπάρχει το αντικείμενο '" + itemToTake + "' σε αυτό το δωμάτιο.";
    }
}
