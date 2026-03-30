package engine.core;

import engine.command.*;
import engine.loader.GameLoader;
import engine.model.Room;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GameLoader loader = new GameLoader();
        List<Room> roomList = loader.loadRooms("data/world.json");

        if (roomList == null || roomList.isEmpty()) return;

        World world = new World(roomList);
        CommandRegistry registry = new CommandRegistry(); // Το Registry μας
        Scanner scanner = new Scanner(System.in);

        System.out.println("Καλώς ήρθατε στο παιχνίδι!");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().toLowerCase().trim();

            if (input.equals("exit")) break;

            // Parser: Χωρίζουμε την είσοδο σε ρήμα και ορίσματα
            String[] tokens = input.split("\\s+");
            String verb = tokens[0];
            String[] commandArgs = new String[tokens.length - 1];
            System.arraycopy(tokens, 1, commandArgs, 0, tokens.length - 1);

            // ΑΝΑΖΗΤΗΣΗ ΕΝΤΟΛΗΣ
            Command cmd = registry.getCommand(verb);

            if (cmd != null) {
                // Πολυμορφισμός: Καλείται η σωστή execute και παίρνουμε το αποτέλεσμα
                String response = cmd.execute(world, commandArgs);
                System.out.println(response);
            } else {
                System.out.println("Δεν γνωρίζω την εντολή '" + verb + "'.");
            }
        }
    }
}
