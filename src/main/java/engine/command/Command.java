package engine.command;

import engine.core.World;

public interface Command {
    // Επιστρέφει String για να το τυπώνει η Main
    void execute(World world, String[] args);
}
