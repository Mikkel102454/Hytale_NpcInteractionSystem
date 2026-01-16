package org.example.npc;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.NpcDialogue;
import org.example.npc.Interaction.dialogue.DialogueManager;

public class Npc {
    String npcName;
    String npcNamespace;
    NpcDialogue[] npcDialogues;

    public Npc (String npcName, String npcNamespace, NpcDialogue[] npcDialogues){
        this.npcName = npcName;
        this.npcNamespace = npcNamespace;
        this.npcDialogues = npcDialogues;
    }

    public void interact(Player player) {
        DialogueManager.startDialogue(this, player);
    }

    public String getNpcName() {
        return npcName;
    }

    public String getNpcNamespace() {
        return npcNamespace;
    }

    public NpcDialogue[] getNpcDialogues() {
        return npcDialogues;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Npc)) return false;
        Npc npc = (Npc) o;
        return npcNamespace.equals(npc.npcNamespace);
    }

    @Override
    public int hashCode() {
        return npcNamespace.hashCode();
    }
}
