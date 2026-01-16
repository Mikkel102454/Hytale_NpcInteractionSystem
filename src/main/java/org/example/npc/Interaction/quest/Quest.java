package org.example.npc.Interaction.quest;

public class Quest {
    Phase[] phases;
    String title;

    public Quest(Phase[] phases, String title){
        this.phases = phases;
        this.title = title;
    }
}
