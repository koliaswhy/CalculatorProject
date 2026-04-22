package engine.command;

import engine.core.World;
import engine.model.Room;

public class GoCommand implements Command {

    @Override
    public void execute(World world, String[] args) {
        // 1. Έλεγχος αν ο χρήστης έδωσε κατεύθυνση
        if (args.length == 0) {
            System.out.println("Πού θέλεις να πας; (π.χ. go north)");
            return;
        }

        String direction = args[0].toLowerCase();

        // 2. Παίρνουμε το τρέχον δωμάτιο
        Room currentRoom = world.getCurrentRoom();

        // 3. Ψάχνουμε στο Map των εξόδων αν υπάρχει η κατεύθυνση
        if (currentRoom.getExits() == null) {
            System.out.println("Δεν υπάρχουν έξοδοι από αυτό το δωμάτιο.");
            return;
        }

        String nextRoomId = currentRoom.getExits().get(direction);

        if (nextRoomId == null) {
            System.out.println("Δεν μπορείς να πας προς τα εκεί! (Διαθέσιμες έξοδοι: " + currentRoom.getExits().keySet() + ")");
            return;
        }

        // 4. Βρίσκουμε το επόμενο δωμάτιο από το World χρησιμοποιώντας το ID
        Room nextRoom = world.getRoomById(nextRoomId);

        if (nextRoom == null) {
            System.out.println("Σφάλμα: Το δωμάτιο με ID '" + nextRoomId + "' δεν βρέθηκε στον κόσμο!");
            return;
        }

        // 5. Ενημερώνουμε τον κόσμο για τη νέα τοποθεσία
        world.setCurrentRoom(nextRoom);

        // 6. Τύπωμα πληροφοριών νέου δωματίου
        System.out.println("Μετακινήθηκες στο: " + nextRoom.getName());
        System.out.println(nextRoom.getDescription());
    }
}
