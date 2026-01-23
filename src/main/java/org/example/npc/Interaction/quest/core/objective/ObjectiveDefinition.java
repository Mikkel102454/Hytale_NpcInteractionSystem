package org.example.npc.Interaction.quest.core.objective;

public class ObjectiveDefinition {
    String id;
    String description;

    public ObjectiveDefinition(String id, String description) {
        this.id = id;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }
}
