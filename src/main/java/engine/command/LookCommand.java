package engine.command;

import engine.core.World;
import engine.model.Room;

public class LookCommand implements Command {

    @Override
    public String execute(World world, String[] args) {
        // Παίρνουμε το τρέχον δωμάτιο από τον κόσμο
        Room currentRoom = world.getCurrentRoom();

        if (currentRoom == null) {
            return "Σφάλμα: Δεν βρίσκεσαι σε κάποιο δωμάτιο!";
        }

        // Φτιάχνουμε το κείμενο που θα δει ο παίκτης
        StringBuilder sb = new StringBuilder();
        sb.append("--- ").append(currentRoom.getName()).append(" ---\n");
        sb.append(currentRoom.getDescription()).append("\n");

        // Προαιρετικά: Δείξε τις εξόδους
        if (currentRoom.getExits() != null && !currentRoom.getExits().isEmpty()) {
            sb.append("Έξοδοι: ").append(currentRoom.getExits().keySet());
        }

        return sb.toString();
    }
}
