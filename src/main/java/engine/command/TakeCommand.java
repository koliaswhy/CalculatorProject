package engine.command;

import engine.core.World;
import engine.model.Room;
import engine.model.Item; // Βεβαιώσου ότι έχεις την κλάση Item
import java.util.List;

public class TakeCommand implements Command {

    @Override
    public void execute(World world, String[] args) {
        // 1. Έλεγχος αν ο χρήστης είπε τι θέλει να πάρει
        if (args.length == 0) {
            System.out.println("Τι θέλεις να πάρεις;");
            return;
        }

        String itemToTakeName = args[0].toLowerCase();
        Room currentRoom = world.getCurrentRoom();
        List<Item> itemsInRoom = currentRoom.getItems();

        // 2. Έλεγχος αν το δωμάτιο έχει αντικείμενα
        if (itemsInRoom == null || itemsInRoom.isEmpty()) {
            System.out.println("Δεν υπάρχει τίποτα εδώ για να πάρεις.");
            return;
        }

        // 3. Αναζήτηση και αφαίρεση
        Item foundItem = null;
        for (Item item : itemsInRoom) {
            if (item.getId().toLowerCase().equals(itemToTakeName) ||
                    item.getName().toLowerCase().equals(itemToTakeName)) {
                foundItem = item;
                break;
            }
        }

        if (foundItem != null) {
            itemsInRoom.remove(foundItem);
            // Σημείωση: Εδώ θα προστεθεί στο μέλλον η γραμμή:
            // world.getPlayer().addItemToInventory(foundItem);
            System.out.println("Πήρες το αντικείμενο: " + foundItem.getName());
        } else {
            System.out.println("Δεν υπάρχει το αντικείμενο '" + itemToTakeName + "' σε αυτό το δωμάτιο.");
        }
    }
}
