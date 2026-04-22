package engine.model; // Βεβαιώσου ότι το πακέτο είναι σωστό (model αντί για core)

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class room {
    private String id;
    private String description;

    @JsonProperty("exits")
    private Map<String, String> exits; // Στο JSON οι έξοδοι είναι IDs (Strings), όχι αντικείμενα Room

    @JsonProperty("items")
    private List<Item> items = new ArrayList<>();

    @JsonProperty("npcs")
    private List<NPC> npcs = new ArrayList<>();

    // Default constructor για την Jackson
    public room() {
        this.exits = new HashMap<>();
        this.items = new ArrayList<>();
        this.npcs = new ArrayList<>();
    }

    public room(String id, String description) {
        this();
        this.id = id;
        this.description = description;
    }

    // Getters και Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Map<String, String> getExits() { return exits; }
    public void setExits(Map<String, String> exits) { this.exits = exits; }

    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }

    public List<NPC> getNpcs() { return npcs; }
    public void setNpcs(List<NPC> npcs) { this.npcs = npcs; }

    // Βοηθητική μέθοδος για την TalkCommand
    public NPC findNPC(String name) {
        if (npcs == null) return null;
        for (NPC npc : npcs) {
            if (npc.getName().equalsIgnoreCase(name)) {
                return npc;
            }
        }
        return null;
    }

    // Η μέθοδος που είχες για να παίρνεις το επόμενο δωμάτιο (χρησιμοποιείται από την GoCommand)
    public String getExit(String direction) {
        return exits.get(direction.toLowerCase());
    }
}
