package engine.command;

import engine.core.World;
import engine.model.Room;

public class MoveCommand implements Command {

    @Override
    public void execute(World world, String[] args) {
        // 1. Έλεγχος αν δόθηκε κατεύθυνση
        if (args.length == 0) {
            System.out.println("Προς τα πού θέλεις να πας;");
            return;
        }

        String direction = args[0].toLowerCase();
        Room currentRoom = world.getCurrentRoom();

        // 2. Έλεγχος αν υπάρχει η έξοδος
        String nextRoomId = currentRoom.getExits().get(direction);

        if (nextRoomId == null) {
            System.out.println("Δεν υπάρχει έξοδος προς τα εκεί.");
        }

        // 3. Εύρεση του επόμενου δωματίου
        Room nextRoom = world.getRoomById(nextRoomId);

        if (nextRoom == null) {
            System.out.println("Σφάλμα: Το δωμάτιο " + nextRoomId + " δεν υπάρχει στον κόσμο.");
            return;
        }

        // 4. Μετακίνηση
        world.setCurrentRoom(nextRoom);

        System.out.println("Πήγες στο: " + nextRoom.getName());
        System.out.println(nextRoom.getDescription());
    }
}
