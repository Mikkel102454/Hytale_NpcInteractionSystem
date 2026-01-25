package org.example.npc;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.entity.UUIDComponent;
import com.hypixel.hytale.server.core.modules.entity.component.TransformComponent;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.Main;
import org.example.files.DialogueFile;
import org.example.files.NpcFile;
import org.example.files.QuestFile;
import org.example.files.SaveFile;
import org.example.npc.Interaction.dialogue.Dialogue;
import org.example.npc.Interaction.quest.core.quest.QuestDefinition;
import org.example.util.FileUtils;

import java.util.*;

public class NPCManager {
    static Map<Npc, Map<Ref<EntityStore>, String>> npcList = new HashMap<>();

    static Dialogue[] dialogues;
    static Npc[] npcs;
    static QuestDefinition[] questDefinitions;

    public record NpcLookupResult(Npc npc, String uuid) {}

    public static void load() {
        JsonArray data = SaveFile.readNpcFile();

        for(JsonElement element : data){
            JsonObject object = element.getAsJsonObject();

            String namespace = object.get("namespace").getAsString();
            Npc npc = getNpcFromNamespace(namespace);

            Map<Ref<EntityStore>, String> npcList = new HashMap<>();

            for(JsonElement element1 : object.get("npcs").getAsJsonArray()) {
                JsonObject npcObject = element.getAsJsonObject();
                UUID uuid = UUID.fromString(npcObject.get("uuid").getAsString());
                String id = npcObject.get("id").getAsString();

                //TODO save npc and load them
                //Universe.get().get

                //npcList.put(uuid, id);
            }
            NPCManager.npcList.put(npc, npcList);
        }
    }
    public static void save() {
        JsonArray data = new JsonArray();

        for(Map.Entry<Npc, Map<Ref<EntityStore>, String>> entry : npcList.entrySet()) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("namespace", entry.getKey().getNpcNamespace());

            JsonArray npcs = new JsonArray();

            for(Map.Entry<Ref<EntityStore>, String> entry2 : entry.getValue().entrySet()) {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("uuid", entry2.getKey().getStore().getComponent(entry2.getKey(), UUIDComponent.getComponentType()).getUuid().toString());

                jsonObject2.addProperty("id", entry2.getValue());

                npcs.add(jsonObject2);
            }
            jsonObject.add("npcs", npcs);
            data.add(jsonObject);
        }

        SaveFile.saveNpcFile(data);
    }

    public static boolean addNpc(Ref<EntityStore> entityRef, String namespace, String uuid) {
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
                .computeIfAbsent(npc, k -> new HashMap<>())
                .put(entityRef, uuid);

        return true;
    }

    public static NpcLookupResult getNpc(Ref<EntityStore> entityRef) {
        for (Map.Entry<Npc, Map<Ref<EntityStore>, String>> entry : npcList.entrySet()) {
            String uuid = entry.getValue().get(entityRef);
            if (uuid != null) {
                return new NpcLookupResult(entry.getKey(), uuid);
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
        dialogues = DialogueFile.getAllDialogues(null);
        questDefinitions = QuestFile.getAllQuests(null);
    }

    public static Dialogue[] getAllNamespaceDialogue(String namespace){
        List<Dialogue> dialogueList = new ArrayList<>();
        for (Dialogue dialogue : dialogues){
            if(dialogue.getPrefixId().equals(namespace)) dialogueList.add(dialogue);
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
                if(dialogue.getId().equals(ids[1]) && dialogue.getPrefixId().equals(ids[0])) return dialogue;
            }
        }

        Main.LOGGER.atWarning().log("Tried to get unknown dialogue: " + id);
        Main.LOGGER.atWarning().log("-- All available dialogues --");
        for(Dialogue dialogue : dialogues){
            Main.LOGGER.atWarning().log(dialogue.getPrefixId() + ":" + dialogue.getId());

        }

        return null;
    }

    public static QuestDefinition getQuestFromId(String id){
        String[] ids = id.split(":");

        if(ids.length > 1){
            for(QuestDefinition questDefinition : questDefinitions){
                if(questDefinition.getId().equals(ids[1]) && questDefinition.getPrefixId().equals(ids[0])) return questDefinition;
            }
        }

        Main.LOGGER.atWarning().log("Tried to get unknown quest: " + id);
        Main.LOGGER.atWarning().log("-- All available dialogues --");
        for(QuestDefinition questDefinition : questDefinitions){
            Main.LOGGER.atWarning().log(questDefinition.getPrefixId() + ":" + questDefinition.getId());

        }

        return null;
    }
}
