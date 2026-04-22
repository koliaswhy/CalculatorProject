package engine.command;

import engine.core.World;
import engine.model.NPC;
import engine.model.Room;

public class TalkCommand implements Command {

    @Override
    public void execute(World world, String[] args) {
        if (args.length == 0) {
            System.out.println("Με ποιον θέλεις να μιλήσεις;");
            return;
        }

        String targetName = args[0];
        Room currentRoom = world.getCurrentRoom();
        NPC foundNpc = currentRoom.findNPC(targetName);

        if (foundNpc != null) {
            System.out.println(foundNpc.getName() + ": \"" + foundNpc.getDialogue() + "\"");
        } else {
            System.out.println("Δεν υπάρχει κάποιος με το όνομα '" + targetName + "' εδώ.");
        }
    }
}
