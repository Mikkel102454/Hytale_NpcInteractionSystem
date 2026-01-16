package org.example.npc;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.Main;
import org.example.files.DialogueFile;
import org.example.files.NpcFile;
import org.example.npc.Interaction.dialogue.Dialogue;
import org.example.util.FileUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NPCManager {
    static Map<Npc, List<Ref<EntityStore>>> npcList = new HashMap<>();

    static Dialogue[] dialogues;
    static Npc[] npcs;

    public static boolean addNpc(Ref<EntityStore> entityRef, String namespace) {
        Npc npc = getNpcFromNamespace(namespace);
        if (npc == null){
            Main.LOGGER.atWarning().log("Could not find npc namespace: " + namespace);
            Main.LOGGER.atWarning().log("All available namespaces:");

            for(Npc npc1 : npcs){
                Main.LOGGER.atWarning().log(npc1.getNpcNamespace());
            }

            return false;
        }

        npcList
                .computeIfAbsent(npc, k -> new ArrayList<>())
                .add(entityRef);

        return true;
    }

    public static Npc getNpc(Ref<EntityStore> entityRef) {
        for (Map.Entry<Npc, List<Ref<EntityStore>>> entry : npcList.entrySet()) {
            if (entry.getValue().contains(entityRef)) {
                return entry.getKey();
            }
        }
        return null;
    }

    public static void LoadAllConfiguration(){
        FileUtils.ensureMainDirectory();
        FileUtils.ensureDirectory(FileUtils.NPC_DIRECTORY_PATH);
        FileUtils.ensureDirectory(FileUtils.DIALOGUE_DIRECTORY_PATH);
        FileUtils.ensureDirectory(FileUtils.QUEST_DIRECTORY_PATH);

        npcs = NpcFile.getAllNpc(null);
        dialogues = DialogueFile.getDialogues(null);
    }

    public static Dialogue[] getAllNamespaceDialogue(String namespace){
        List<Dialogue> dialogueList = new ArrayList<>();
        for (Dialogue dialogue : dialogues){
            if(dialogue.getDialogPrefixId().equals(namespace)) dialogueList.add(dialogue);
        }
        return dialogueList.toArray(new Dialogue[0]);
    }

    public static Npc getNpcFromNamespace(String namespace){
        for (Npc npc : npcs){
            if(npc.getNpcNamespace().equals(namespace)) return npc;
        }
        return null;
    }

    public static Dialogue getDialogueFromId(String id){
        String[] ids = id.split(":");

        if(ids.length > 1){
            for(Dialogue dialogue : dialogues){
                if(dialogue.getDialogId().equals(ids[1]) && dialogue.getDialogPrefixId().equals(ids[0])) return dialogue;
            }
        }

        Main.LOGGER.atWarning().log("Tried to get unknown dialogue: " + id);
        Main.LOGGER.atWarning().log("-- All available dialogues --");
        for(Dialogue dialogue : dialogues){
            Main.LOGGER.atWarning().log(dialogue.getDialogPrefixId() + ":" + dialogue.getDialogId());

        }

        return null;
    }
}
