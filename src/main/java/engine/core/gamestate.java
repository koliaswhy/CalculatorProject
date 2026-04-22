package engine.core;

import engine.model.room;
import java.util.HashMap;
import java.util.Map;

public class gamestate {
    private Player player;
    private Map<String, room> rooms;
    private boolean isFinished;

    // Διορθωμένος Constructor: Δέχεται τον παίκτη κατά τη δημιουργία
    public gamestate(Player player) {
        this.player = player;
        this.rooms = new HashMap<>();
        this.isFinished = false;
    }

    // Προσθήκη δωματίου στο "σύμπαν" του παιχνιδιού
    public void addRoom(room room) {
        rooms.put(room.getId(), room);
    }

    public room getRoom(String id) {
        return rooms.get(id);
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public boolean isFinished() {
        return isFinished;
    }

    public void setFinished(boolean finished) {
        isFinished = finished;
    }
}
