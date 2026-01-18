package org.example.npc.Interaction.dialogue;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.NPCManager;

public class DialogueInstance {
    Ref<EntityStore> playerRef;
    Dialogue dialogue;
    VoiceLine currentVoiceLine;
    int currentVoiceLineEntryIndex;
    boolean choicesShown;
    boolean ended;

    public enum DialogState {
        CHANGE_LINE,
        SHOW_CHOICES,
        CHOICE_INDEX_ERROR,
        END_DIALOGUE,
        CHANGE_VOICELINE,
        TRANSFER_DIALOGUE,
        UNKNOWN_DIALOGUE,
        ERROR
    }

    public DialogueInstance(Ref<EntityStore> playerRef, Dialogue dialogue) {
        this.playerRef = playerRef;
        startDialogue(dialogue);
    }

    public DialogState interact(int choiceIndex){
        if(!(currentVoiceLineEntryIndex + 1 >= currentVoiceLine.getLines().length)){
            // Skip to next voice line entry
            currentVoiceLineEntryIndex++;
            return DialogState.CHANGE_LINE;
        }
        if(!choicesShown){
            choicesShown = true;
            return DialogState.SHOW_CHOICES;
        }
        if (choiceIndex != -1){
            if (choiceIndex >= currentVoiceLine.getResponses().length) return DialogState.CHOICE_INDEX_ERROR;
            Choice choice = currentVoiceLine.getResponses()[choiceIndex];

            switch (choice.getType()) {
                case CONTINUE -> {
                    if(choice.getNext() == null){
                        ended = true;
                        return DialogState.END_DIALOGUE;
                    }
                    for (VoiceLine voiceLine : dialogue.getLines()){
                        if (voiceLine.getName().equals(choice.getNext())) {
                            currentVoiceLine = voiceLine;
                            currentVoiceLineEntryIndex = 0;
                            choicesShown = false;
                            return DialogState.CHANGE_VOICELINE;
                        }
                    }
                }
                case END_DIALOGUE -> {
                    ended = true;
                    return DialogState.END_DIALOGUE;
                }
                case TRANSFER_DIALOGUE -> {
                    dialogue = NPCManager.getDialogueFromId(choice.getParameter1());
                    return startDialogue(dialogue);
                }
            }
        }
        return DialogState.ERROR;
    }

    DialogState startDialogue(Dialogue dialogue){
        if(dialogue == null) return DialogState.UNKNOWN_DIALOGUE;
        this.dialogue = dialogue;
        this.choicesShown = false;
        this.currentVoiceLineEntryIndex = 0;
        this.ended = false;
        String startVoiceLineId = dialogue.getStartVoiceLineId();
        for (VoiceLine voiceLine : dialogue.getLines()){
            if(voiceLine.getName().equals(startVoiceLineId)){
                this.currentVoiceLine = voiceLine;
                return DialogState.TRANSFER_DIALOGUE;
            }
        }
        return DialogState.UNKNOWN_DIALOGUE;
    }

    public Ref<EntityStore> getPlayerRef() {
        return playerRef;
    }

    public Dialogue getDialogue() {
        return dialogue;
    }

    public VoiceLine getCurrentVoiceLine() {
        return currentVoiceLine;
    }
}
