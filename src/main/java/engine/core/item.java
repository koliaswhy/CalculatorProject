package engine.core;

public class item {
    private String id;          // Μοναδικό ID όπως το silver key
    private String name;        // Το όνομα που βλέπει ο παίκτης όπως silver key
    private String description; // Η περιγραφή όταν ο παίκτης κάνει "examine"

    public item(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
