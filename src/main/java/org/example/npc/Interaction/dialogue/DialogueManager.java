package org.example.npc.Interaction.dialogue;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.NPCManager;
import org.example.npc.Npc;

import java.awt.*;
import java.util.Map;

public class DialogueManager {
    static Map<PlayerRef, DialogueInstance> ongoingDialogues;

    public static void startDialogue(Npc npc, Player player) {
        if(ongoingDialogues.containsKey(player.getReference())) {
            player.sendMessage(Message.translation("You are already in a dialogue!").color(Color.red));
        }
        Dialogue dialogue = NPCManager.getDialogueFromId(npc.getNpcNamespace() + ":" + npc.getNpcDialogues()[0].getDialogueName());
        if(dialogue == null) return;

        dialogue.startDialogue(player);
        ongoingDialogues.put(player.getPlayerRef(), new DialogueInstance(player.getPlayerRef(), dialogue));
    }

    public void interactWithDialogue(PlayerRef playerRef, int option){
        if(!ongoingDialogues.containsKey(playerRef)) {
            playerRef.sendMessage(Message.translation("You not in a dialogue!").color(Color.red));
        }

        DialogueInstance dialogueInstance = ongoingDialogues.get(playerRef);
        DialogueInstance.DialogState state = dialogueInstance.interact(option);

        switch (state) {
            //TODO MAKE STATE HANDLERS
            // handle each state we get back
            // change ui as needed or close
        }
    }
}
