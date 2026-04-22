package engine.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Room {
    private String id;
    private String name;
    private String description;

    @JsonProperty("exits")
    private Map<String, String> exits;

    // Αλλάζουμε το String σε Item για να δουλέψει η TakeCommand
    @JsonProperty("items")
    private List<Item> items = new ArrayList<>();

    // Προσθέτουμε τη λίστα για τους NPCs (Εβδομάδα 5 - Το κομμάτι σου!)
    @JsonProperty("npcs")
    private List<NPC> npcs = new ArrayList<>();

    public Room() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Map<String, String> getExits() { return exits; }
    public void setExits(Map<String, String> exits) { this.exits = exits; }

    // Getter και Setter για Items (με τύπο Item)
    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }

    // Getter και Setter για NPCs
    public List<NPC> getNpcs() { return npcs; }
    public void setNpcs(List<NPC> npcs) { this.npcs = npcs; }

    /**
     * Βοηθητική μέθοδος για την TalkCommand σου
     */
    public NPC findNPC(String name) {
        if (npcs == null) return null;
        for (NPC npc : npcs) {
            if (npc.getName().equalsIgnoreCase(name)) {
                return npc;
            }
        }
        return null;
    }
}