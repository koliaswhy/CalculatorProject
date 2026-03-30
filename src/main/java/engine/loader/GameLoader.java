package engine.loader;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import engine.model.Room;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class GameLoader {
    private ObjectMapper mapper = new ObjectMapper();

    public List<Room> loadRooms(String filePath) {
        try {
            // Διαβάζει το JSON και το μετατρέπει σε λίστα από αντικείμενα Room
            return mapper.readValue(new File(filePath), new TypeReference<List<Room>>(){});
        } catch (IOException e) {
            System.err.println("Σφάλμα κατά τη φόρτωση των δωματίων: " + e.getMessage());
            return null;
        }
    }
}
