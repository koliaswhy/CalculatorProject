package engine.model;

public class NPC {
    private String id;
    private String name;
    private String dialogue;

    // Default constructor για την Jackson
    public NPC() {}

    public NPC(String id, String name, String dialogue) {
        this.id = id;
        this.name = name;
        this.dialogue = dialogue;
    }

    // Getters και Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDialogue() { return dialogue; }
}
