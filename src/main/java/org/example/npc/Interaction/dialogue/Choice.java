package org.example.npc.Interaction.dialogue;

public class Choice {
    public enum Type {
        CONTINUE,
        QUEST_END,
        QUEST_BEGIN,
        END_DIALOGUE,
        TRANSFER_DIALOGUE
    }
    Type type;

    String text;
    String next;
    String parameter1;

    public Choice(Type type, String text, String next, String parameter1){
        this.type = type;
        this.text = text;
        this.next = next;
        this.parameter1 = parameter1;
    }

    public Type getType() {
        return type;
    }

    public String getText() {
        return text;
    }

    public String getNext() {
        return next;
    }

    public String getParameter1() {
        return parameter1;
    }
}
