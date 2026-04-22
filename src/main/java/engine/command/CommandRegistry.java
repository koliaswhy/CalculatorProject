package engine.command;

import java.util.HashMap;
import java.util.Map;

public class CommandRegistry {
    private final Map<String, Command> commands = new HashMap<>();

    public CommandRegistry() {
        // Δημιουργία των αντικειμένων
        Command go = new GoCommand();
        Command look = new LookCommand();
        Command take = new TakeCommand();
        Command talk = new TalkCommand();

        // Αντιστοίχιση λέξεων με κλάσεις (Synonyms)
        commands.put("go", go);
        commands.put("move", go);
        commands.put("walk", go);

        commands.put("look", look);
        commands.put("examine", look);

        commands.put("take", take);
        commands.put("grab", take);
        commands.put("get", take);

        commands.put("talk", talk);
        commands.put("speak", talk);
        commands.put("chat", talk);
    }

    public Command getCommand(String verb) {
        return commands.get(verb.toLowerCase());
    }
}
