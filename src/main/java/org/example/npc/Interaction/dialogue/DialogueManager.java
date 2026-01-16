package org.example.npc.Interaction.dialogue;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.NPCManager;
import org.example.npc.Npc;

public class DialogueManager {
    public static void startDialogue(Npc npc, Player player) {
        Dialogue dialogue = NPCManager.getDialogueFromId(npc.getNpcNamespace() + ":" + npc.getNpcDialogues()[0].getDialogueName());
        if(dialogue == null) return;

        dialogue.startDialogue(player);
    }
}
