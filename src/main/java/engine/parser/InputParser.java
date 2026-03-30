package engine.parser;

import engine.command.Command; // Πρόσεξε: το πακέτο σου είναι engine.command
import java.util.*;

public class InputParser {

    // Το λεξικό που συνδέει λέξεις με εντολές (για την αναφορά σου)
    private final Map<String, Command> commands = new HashMap<>();

    // Η λίστα με τις άχρηστες λέξεις (το Φίλτρο)
    private final List<String> stopWords = Arrays.asList(
            "to", "the", "at", "in", "into", "στο", "στη", "στην", "το", "τη", "την", "με"
    );

    public InputParser() {
        // Εδώ θα συνδέεις τις λέξεις με τις κλάσεις των παιδιών
        // π.χ. commands.put("go", new GoCommand());
    }

    public ParsedInput parse(String input) {
        // Έλεγχος για άδειο input
        if (input == null || input.trim().isEmpty()) {
            return new ParsedInput(null, new String[0]);
        }

        // 1. Μικρά γράμματα και σπάσιμο σε λέξεις
        String[] allWords = input.toLowerCase().trim().split("\\s+");
        String verb = allWords[0];

        // 2. ΕΦΑΡΜΟΓΗ ΦΙΛΤΡΟΥ (Stop Words)
        List<String> filteredArgs = new ArrayList<>();
        for (int i = 1; i < allWords.length; i++) {
            if (!stopWords.contains(allWords[i])) {
                filteredArgs.add(allWords[i]);
            }
        }

        // 3. Εύρεση της εντολής
        Command cmd = commands.get(verb);

        // 4. Επιστροφή του αποτελέσματος
        return new ParsedInput(cmd, filteredArgs.toArray(new String[0]));
    }
}