package engine.command;

import engine.core.World;
import engine.model.Room;

public class GoCommand implements Command {

    @Override
    public String execute(World world, String[] args) {
        // 1. Έλεγχος αν ο χρήστης έδωσε κατεύθυνση (π.χ. "go north")
        // Το args[0] θα είναι το "north" αν ο Parser σπάσει σωστά την πρόταση.
        if (args.length == 0) {
            return "Πού θέλεις να πας; (π.χ. go north)";
        }

        String direction = args[0].toLowerCase();

        // 2. Παίρνουμε το τρέχον δωμάτιο
        Room currentRoom = world.getCurrentRoom();

        // 3. Ψάχνουμε στο Map των εξόδων αν υπάρχει η κατεύθυνση
        String nextRoomId = currentRoom.getExits().get(direction);

        if (nextRoomId == null) {
            return "Δεν μπορείς να πας προς τα εκεί! (Διαθέσιμες έξοδοι: " + currentRoom.getExits().keySet() + ")";
        }

        // 4. Βρίσκουμε το επόμενο δωμάτιο από το World χρησιμοποιώντας το ID
        Room nextRoom = world.getRoomById(nextRoomId);

        if (nextRoom == null) {
            return "Σφάλμα: Το δωμάτιο με ID '" + nextRoomId + "' δεν βρέθηκε στον κόσμο!";
        }

        // 5. Ενημερώνουμε τον κόσμο για τη νέα τοποθεσία
        world.setCurrentRoom(nextRoom);

        return "Μετακινήθηκες στο: " + nextRoom.getName() + "\n" + nextRoom.getDescription();
    }
}
