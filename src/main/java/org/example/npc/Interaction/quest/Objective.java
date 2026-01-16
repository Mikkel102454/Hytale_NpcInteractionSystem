package org.example.npc.Interaction.quest;

public class Objective {
    public enum Type {
        COMBAT,
        FETCH,
        DELIVERY,
        ESCORT,
        INVESTIGATION,
        EXPLORATION,
        FIND
    }
    Type type;
    String description;

    public Objective(Type type, String description){
        this.type = type;
        this.description = description;
    }
}
