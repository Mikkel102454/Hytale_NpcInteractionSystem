package org.example.npc.Interaction.dialogue;

import java.util.Map;

public class VoiceLine {
    String name;
    String[] lines;
    Choice[] responses;

    public VoiceLine(String name, String[] lines, Choice[] responses){
        this.name = name;
        this.lines = lines;
        this.responses = responses;
    }

    public String[] getLines() {
        return lines;
    }

    public Choice[] getResponses() {
        return responses;
    }

    public String getName() {
        return name;
    }
}
