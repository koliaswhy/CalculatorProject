package engine.model;

import java.util.Map;
import java.util.List;

public class Room {
    private String id;
    private String name;
    private String description;
    private Map<String, String> exits;
    private List<String> items;

    public Room() {} // Απαραίτητο για τον Loader

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Map<String, String> getExits() { return exits; }
    public void setExits(Map<String, String> exits) { this.exits = exits; }

    public List<String> getItems() { return items; }
    public void setItems(List<String> items) { this.items = items; }
}