package org.example.npc.Interaction.dialogue;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.packets.interface_.CustomUIEventBindingType;
import com.hypixel.hytale.protocol.packets.interface_.Page;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.ui.builder.EventData;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.Main;
import org.example.npc.NPCManager;
import org.example.npc.Npc;
import org.example.ui.DialogueGui;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class DialogueManager {
    static Map<Ref<EntityStore>, DialogueInstance> ongoingDialogues = new HashMap<>();

    public static void startDialogue(Npc npc, Player player) {
        if(ongoingDialogues.containsKey(player.getReference())) {
            player.sendMessage(Message.translation("You are already in a dialogue!").color(Color.red));
        }
        Dialogue dialogue = NPCManager.getDialogueFromId(npc.getNpcNamespace() + ":" + npc.getNpcDialogues()[0].getDialogueName());
        if(dialogue == null) return;

        DialogueInstance dialogueInstance = new DialogueInstance(player.getReference(), dialogue);
        ongoingDialogues.put(player.getReference(), dialogueInstance);
        dialogue.startDialogue(player, dialogueInstance);
    }

    public static void interactWithDialogue(Ref<EntityStore> playerRef, int option, DialogueGui dialogueGui){
        if(!playerRef.isValid()){
            ongoingDialogues.remove(playerRef);
            return;
        }
        Store<EntityStore> store = playerRef.getStore();
        Player player = store.getComponent(playerRef, Player.getComponentType());
        assert player != null;

        if(!ongoingDialogues.containsKey(playerRef)) {
            player.sendMessage(Message.translation("You not in a dialogue!").color(Color.red));
        }

        DialogueInstance dialogueInstance = ongoingDialogues.get(playerRef);
        DialogueInstance.DialogState state = dialogueInstance.interact(option);

        switch (state) {
            case CHANGE_LINE -> {
                dialogueGui.updateDialogue(dialogueInstance.getCurrentVoiceLine().lines[dialogueInstance.currentVoiceLineEntryIndex]);
            }
            case END_DIALOGUE -> {
                player.getPageManager().setPage(playerRef, store, Page.None);
                ongoingDialogues.remove(playerRef);
            }
            case CHANGE_VOICELINE, TRANSFER_DIALOGUE -> {
                dialogueGui.updateDialogue(dialogueInstance.getCurrentVoiceLine().lines[dialogueInstance.currentVoiceLineEntryIndex]);

                dialogueGui.updateChoices(new Choice[0]);
            }
            case SHOW_CHOICES -> {
                dialogueGui.updateChoices(dialogueInstance.getCurrentVoiceLine().getResponses());
            }
            case UNKNOWN_DIALOGUE -> {
                player.sendMessage(Message.translation("A unexpected error occurred while processing dialogue interaction").color(Color.red));
                Main.LOGGER.atSevere().log("Something tried to access a dialogue that dont exist. Dialog: " + dialogueInstance.getDialogue().getDialogPrefixId() + ":" + dialogueInstance.getDialogue().getDialogId());
            }
            case CHOICE_INDEX_ERROR -> {
                player.sendMessage(Message.translation("A unexpected error occurred while processing dialogue interaction").color(Color.red));
                Main.LOGGER.atSevere().log("Something tried to access a dialogue choice that dont exist. Dialog: " + dialogueInstance.getDialogue().getDialogPrefixId() + ":" + dialogueInstance.getDialogue().getDialogId());
            }
            case ERROR -> {
                player.sendMessage(Message.translation("A unexpected error occurred while processing dialogue interaction").color(Color.red));
                Main.LOGGER.atSevere().log("A unexpected error occurred while processing dialogue interaction. Dialog: " + dialogueInstance.getDialogue().getDialogPrefixId() + ":" + dialogueInstance.getDialogue().getDialogId());
            }
        }
    }
}
