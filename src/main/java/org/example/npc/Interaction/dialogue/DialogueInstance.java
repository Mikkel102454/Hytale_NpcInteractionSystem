package org.example.npc.Interaction.dialogue;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.NPCManager;

import java.util.ArrayList;
import java.util.List;

public class DialogueInstance {
    Ref<EntityStore> playerRef;
    Dialogue dialogue;
    VoiceLine currentVoiceLine;
    int currentVoiceLineEntryIndex;
    boolean choicesShown;
    boolean ended;
    String parameter1;

    public enum DialogueState {
        CHANGE_LINE,
        SHOW_CHOICES,
        CHOICE_INDEX_ERROR,
        END_DIALOGUE,
        CHANGE_VOICELINE,
        TRANSFER_DIALOGUE,
        QUEST_BEGIN,
        QUEST_END,
        IGNORE,
        UNKNOWN_DIALOGUE,
        ERROR
    }

    public DialogueInstance(Ref<EntityStore> playerRef, Dialogue dialogue) {
        this.playerRef = playerRef;
        startDialogue(dialogue);
    }

    public DialogueState[] interact(int choiceIndex){
        List<DialogueState> dialogueStates = new ArrayList<>();
        if(!(currentVoiceLineEntryIndex + 1 >= currentVoiceLine.getLines().length)){
            // Skip to next voice line entry
            currentVoiceLineEntryIndex++;
            dialogueStates.add(DialogueState.CHANGE_LINE);
            return dialogueStates.toArray(new DialogueState[0]);
        }
        if(!choicesShown){
            if(currentVoiceLine.getChoices().length == 0) {
                dialogueStates.add(DialogueState.END_DIALOGUE);
                return dialogueStates.toArray(new DialogueState[0]);
            }
            choicesShown = true;
            dialogueStates.add(DialogueState.SHOW_CHOICES);
            return dialogueStates.toArray(new DialogueState[0]);
        }
        if (choiceIndex != -1){
            if (choiceIndex >= currentVoiceLine.getChoices().length){
                dialogueStates.add(DialogueState.CHOICE_INDEX_ERROR);
                return dialogueStates.toArray(new DialogueState[0]);
            }
            Choice choice = currentVoiceLine.getChoices()[choiceIndex];

            switch (choice.getType()) {
                case CONTINUE -> {
                    if(choice.getNext() == null){
                        ended = true;
                        dialogueStates.add(DialogueState.END_DIALOGUE);
                        return dialogueStates.toArray(new DialogueState[0]);
                    }
                    for (VoiceLine voiceLine : dialogue.getLines()){
                        if (voiceLine.getName().equals(choice.getNext())) {
                            currentVoiceLine = voiceLine;
                            currentVoiceLineEntryIndex = 0;
                            choicesShown = false;
                            dialogueStates.add(DialogueState.CHANGE_VOICELINE);
                            return dialogueStates.toArray(new DialogueState[0]);
                        }
                    }
                }
                case END_DIALOGUE -> {
                    ended = true;
                    dialogueStates.add(DialogueState.END_DIALOGUE);
                    return dialogueStates.toArray(new DialogueState[0]);
                }
                case TRANSFER_DIALOGUE -> {
                    dialogue = NPCManager.getDialogueFromId(choice.getParameter1().contains(":") ? choice.getParameter1() : dialogue.getPrefixId() + ":" + choice.getParameter1());
                    dialogueStates.add(startDialogue(dialogue));
                    return dialogueStates.toArray(new DialogueState[0]);
                }
                case QUEST_BEGIN -> {
                    if(choice.getNext() == null){
                        ended = true;
                        dialogueStates.add(DialogueState.END_DIALOGUE);
                    }
                    for (VoiceLine voiceLine : dialogue.getLines()){
                        if (voiceLine.getName().equals(choice.getNext())) {
                            currentVoiceLine = voiceLine;
                            currentVoiceLineEntryIndex = 0;
                            choicesShown = false;
                            dialogueStates.add(DialogueState.CHANGE_VOICELINE);
                        }
                    }

                    parameter1 = choice.getParameter1();
                    dialogueStates.add(DialogueState.QUEST_BEGIN);
                    return dialogueStates.reversed().toArray(new DialogueState[0]);
                }
                case QUEST_END -> {
                    dialogueStates.add(DialogueState.QUEST_END);
                    return dialogueStates.toArray(new DialogueState[0]);
                }
            }
        }
        dialogueStates.add(DialogueState.IGNORE);
        return dialogueStates.toArray(new DialogueState[0]);
    }

    DialogueState startDialogue(Dialogue dialogue){
        if(dialogue == null) return DialogueState.UNKNOWN_DIALOGUE;
        this.dialogue = dialogue;
        this.choicesShown = false;
        this.currentVoiceLineEntryIndex = 0;
        this.ended = false;
        String startVoiceLineId = dialogue.getStartVoiceLineId();
        for (VoiceLine voiceLine : dialogue.getLines()){
            if(voiceLine.getName().equals(startVoiceLineId)){
                this.currentVoiceLine = voiceLine;
                return DialogueState.TRANSFER_DIALOGUE;
            }
        }
        return DialogueState.UNKNOWN_DIALOGUE;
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

    public String getParameter1() {
        return parameter1;
    }
}
