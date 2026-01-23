package org.example.npc.Interaction;

import org.example.npc.Interaction.dialogue.core.condition.Condition;

public class NpcDialogue {
    String dialogueName;
    int priority;
    Condition condition;

    public NpcDialogue(String dialogueName, int priority, Condition condition) {
        this.dialogueName = dialogueName;
        this.priority = priority;
        this.condition = condition;
    }

    public String getDialogueName() {
        return dialogueName;
    }

    public int getPriority() {
        return priority;
    }

    public Condition getCondition() {
        return condition;
    }
}
