package org.example.npc.Interaction.dialogue;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.packets.interface_.Page;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.UUIDComponent;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.Main;
import org.example.npc.Interaction.NpcDialogue;
import org.example.npc.Interaction.quest.core.quest.QuestDefinition;
import org.example.npc.Interaction.quest.QuestManager;
import org.example.npc.NPCManager;
import org.example.npc.Npc;
import org.example.ui.DialogueGui;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DialogueManager {
    static Map<UUID, DialogueInstance> ongoingDialogues = new HashMap<>();

    public static void startDialogue(Npc npc, Ref<EntityStore> playerRef, String npcUuid) {
        Store<EntityStore> store = playerRef.getStore();
        Player player = store.getComponent(playerRef, Player.getComponentType());
        assert player != null;

        UUID uuid = playerRef.getStore().getComponent(playerRef, UUIDComponent.getComponentType()).getUuid();

        if(ongoingDialogues.containsKey(uuid)) {
            player.sendMessage(Message.translation("You are already in a dialogue!").color(Color.red));
            return;
        }

        Dialogue dialogue = null;
        for(NpcDialogue npcDialogue : npc.getNpcDialogues()){
            if(npcDialogue.getCondition().check(playerRef, npcUuid)) dialogue = NPCManager.getDialogueFromId(npcDialogue.getDialogueName().contains(":") ? npcDialogue.getDialogueName() : npc.getNpcNamespace() + ":" + npcDialogue.getDialogueName());
        }
        if(dialogue == null){
            player.sendMessage(Message.translation("This npc does not have any dialogue for you!").color(Color.red));
            return;
        };

        DialogueInstance dialogueInstance = new DialogueInstance(playerRef, dialogue);
        ongoingDialogues.put(uuid, dialogueInstance);
        dialogue.startDialogue(playerRef, dialogueInstance);
    }

    public static void interactWithDialogue(Ref<EntityStore> playerRef, int option, DialogueGui dialogueGui){
        if(!playerRef.isValid()){
            ongoingDialogues.remove(playerRef.getStore().getComponent(playerRef, UUIDComponent.getComponentType()).getUuid());
            return;
        }
        UUID uuid = playerRef.getStore().getComponent(playerRef, UUIDComponent.getComponentType()).getUuid();
        Store<EntityStore> store = playerRef.getStore();
        Player player = store.getComponent(playerRef, Player.getComponentType());
        assert player != null;

        if(!ongoingDialogues.containsKey(uuid)) {
            player.sendMessage(Message.translation("You not in a dialogue!").color(Color.red));
        }

        DialogueInstance dialogueInstance = ongoingDialogues.get(uuid);
        DialogueInstance.DialogueState[] states = dialogueInstance.interact(option);

        for(DialogueInstance.DialogueState state : states){
            switch (state) {
                case IGNORE -> {

                }
                case CHANGE_LINE -> {
                    dialogueGui.updateDialogue(dialogueInstance.getCurrentVoiceLine().lines[dialogueInstance.currentVoiceLineEntryIndex]);
                }
                case END_DIALOGUE -> {
                    player.getPageManager().setPage(playerRef, store, Page.None);
                    ongoingDialogues.remove(uuid);
                }
                case CHANGE_VOICELINE, TRANSFER_DIALOGUE -> {
                    dialogueGui.updateDialogue(dialogueInstance.getCurrentVoiceLine().lines[dialogueInstance.currentVoiceLineEntryIndex]);

                    dialogueGui.updateChoices(new Choice[0]);
                }
                case SHOW_CHOICES -> {
                    dialogueGui.updateChoices(dialogueInstance.getCurrentVoiceLine().getChoices());
                }
                case QUEST_BEGIN -> {
                    QuestDefinition questDefinition = NPCManager.getQuestFromId(
                            dialogueInstance.getParameter1().contains(":") ? dialogueInstance.getParameter1() :
                            dialogueInstance.getDialogue().PrefixId + ":" + dialogueInstance.getParameter1());
                    if(questDefinition != null){
                        QuestManager.startQuest(questDefinition, playerRef);
                    };
                }
                case UNKNOWN_DIALOGUE -> {
                    player.sendMessage(Message.translation("A unexpected error occurred while processing dialogue interaction").color(Color.red));
                    Main.LOGGER.atSevere().log("Something tried to access a dialogue that dont exist. Dialog: " + dialogueInstance.getDialogue().getPrefixId() + ":" + dialogueInstance.getDialogue().getId());
                }
                case CHOICE_INDEX_ERROR -> {
                    player.sendMessage(Message.translation("A unexpected error occurred while processing dialogue interaction").color(Color.red));
                    Main.LOGGER.atSevere().log("Something tried to access a dialogue choice that dont exist. Dialog: " + dialogueInstance.getDialogue().getPrefixId() + ":" + dialogueInstance.getDialogue().getId());
                }
                case ERROR -> {
                    player.sendMessage(Message.translation("A unexpected error occurred while processing dialogue interaction").color(Color.red));
                    Main.LOGGER.atSevere().log("A unexpected error occurred while processing dialogue interaction. Dialog: " + dialogueInstance.getDialogue().getPrefixId() + ":" + dialogueInstance.getDialogue().getId());
                }
            }
        }
    }
}
