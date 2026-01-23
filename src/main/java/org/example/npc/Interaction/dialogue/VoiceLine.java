package org.example.npc.Interaction.dialogue;

public class VoiceLine {
    String name;
    String[] lines;
    Choice[] choices;

    public VoiceLine(String name, String[] lines, Choice[] choices){
        this.name = name;
        this.lines = lines;
        this.choices = choices;
    }

    public String[] getLines() {
        return lines;
    }

    public Choice[] getChoices() {
        return choices;
    }

    public String getName() {
        return name;
    }
}
