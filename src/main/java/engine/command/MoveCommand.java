package engine.command;

import engine.core.World;
import engine.model.Room;

public class MoveCommand implements Command {

    @Override
    public String execute(World world, String[] args) {
        // 1. Έλεγχος αν δόθηκε κατεύθυνση
        if (args.length == 0) {
            return "Προς τα πού θέλεις να πας; (π.χ. move north)";
        }

        String direction = args[0].toLowerCase();
        Room currentRoom = world.getCurrentRoom();

        // 2. Έλεγχος αν υπάρχει η έξοδος
        String nextRoomId = currentRoom.getExits().get(direction);

        if (nextRoomId == null) {
            return "Δεν υπάρχει έξοδος προς τα " + direction + "!";
        }

        // 3. Εύρεση του επόμενου δωματίου
        Room nextRoom = world.getRoomById(nextRoomId);

        if (nextRoom == null) {
            return "Σφάλμα: Το δωμάτιο " + nextRoomId + " δεν υπάρχει στον κόσμο.";
        }

        // 4. Μετακίνηση
        world.setCurrentRoom(nextRoom);

        return "Πήγες στο: " + nextRoom.getName() + "\n" + nextRoom.getDescription();
    }
}
