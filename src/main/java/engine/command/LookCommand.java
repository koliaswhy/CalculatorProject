package engine.command;

import engine.core.World;
import engine.model.Room;
import engine.model.NPC;
import engine.model.Item;

public class LookCommand implements Command {

    @Override
    public void execute(World world, String[] args) { // Αλλαγή σε void
        Room currentRoom = world.getCurrentRoom();

        if (currentRoom == null) {
            System.out.println("Σφάλμα: Δεν βρίσκεσαι σε κάποιο δωμάτιο!");
            return;
        }

        // 1. Τίτλος και Περιγραφή Δωματίου
        System.out.println("\n--- " + currentRoom.getName() + " ---");
        System.out.println(currentRoom.getDescription());

        // 2. Εμφάνιση NPCs (Το δικό σου κομμάτι - Εβδομάδα 5)
        if (currentRoom.getNpcs() != null && !currentRoom.getNpcs().isEmpty()) {
            System.out.print("Εδώ βρίσκεται: ");
            for (NPC npc : currentRoom.getNpcs()) {
                System.out.print("[" + npc.getName() + "] ");
            }
            System.out.println();
        }

        // 3. Εμφάνιση Αντικειμένων
        if (currentRoom.getItems() != null && !currentRoom.getItems().isEmpty()) {
            System.out.print("Αντικείμενα στο χώρο: ");
            for (Item item : currentRoom.getItems()) {
                System.out.print(item.getName() + " ");
            }
            System.out.println();
        }

        // 4. Εμφάνιση Εξόδων
        if (currentRoom.getExits() != null && !currentRoom.getExits().isEmpty()) {
            System.out.println("Έξοδοι: " + currentRoom.getExits().keySet());
        }
        System.out.println(); // Μια κενή γραμμή για ομορφιά
    }
}
