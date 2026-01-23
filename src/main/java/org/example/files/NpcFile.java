package org.example.files;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.example.Main;
import org.example.npc.Interaction.NpcDialogue;
import org.example.npc.Interaction.dialogue.Dialogue;
import org.example.npc.Interaction.dialogue.core.condition.Condition;
import org.example.npc.Interaction.dialogue.core.condition.ConditionDefinition;
import org.example.npc.Interaction.dialogue.core.condition.types.AllCondition;
import org.example.npc.Interaction.dialogue.core.condition.types.AnyCondition;
import org.example.npc.Interaction.dialogue.core.condition.types.NotCondition;
import org.example.npc.Interaction.dialogue.registry.ConditionTypeRegistry;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;
import org.example.npc.Interaction.quest.registry.RewardTypeRegistry;
import org.example.npc.Npc;
import org.example.util.FileUtils;

import java.io.File;
import java.io.FileReader;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class NpcFile {

    public static Npc[] getAllNpc(String path) {
        List<Npc> npcList = new ArrayList<>();

        if (path == null) {
            path = FileUtils.NPC_DIRECTORY_PATH;
        }

        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File[] files = dir.listFiles();
        if (files == null || files.length == 0) {
            return new Npc[0];
        }

        for (File file : files) {
            if (file.isDirectory()) {
                npcList.addAll(
                        Arrays.asList(getAllNpc(file.getAbsolutePath()))
                );
                continue;
            }

            if (!file.isFile()) {
                continue;
            }

            try (FileReader reader = new FileReader(file)) {
                JsonObject jsonObject = JsonParser
                        .parseReader(reader)
                        .getAsJsonObject();

                Npc npc = new Npc(
                        jsonObject.get("name").getAsString(),
                        jsonObject.get("id").getAsString(),
                        getNpcDialogue(jsonObject.get("dialogues").getAsJsonArray())
                );

                npcList.add(npc);

            } catch (Exception e) {
                Main.LOGGER.atSevere().log("Failed to load NPC file: " + file.getAbsolutePath());
                e.printStackTrace();
            }
        }

        if(path.isEmpty()) Main.LOGGER.atInfo().log("Loaded " + npcList.toArray().length + " Npc Files");
        return npcList.toArray(new Npc[0]);
    }

    static NpcDialogue[] getNpcDialogue(JsonArray dialogueArray) {
        List<NpcDialogue> npcDialogueList = new ArrayList<>();

        if (dialogueArray == null) {
            return new NpcDialogue[0];
        }

        for (JsonElement element : dialogueArray) {
            JsonObject obj = element.getAsJsonObject();

            String start = obj.get("start").getAsString();
            int priority = obj.get("priority").getAsInt();
            Condition condition = obj.has("conditions") ?
                parseConditions(obj.get("conditions").getAsJsonObject()) :
                new Condition(new Condition[0], new ConditionDefinition[0]);

            npcDialogueList.add(
                new NpcDialogue(
                    start,
                    priority,
                    condition
                )
            );
        }

        return npcDialogueList.toArray(new NpcDialogue[0]);
    }

    static Condition parseConditions(JsonObject jsonObject) {
        if (jsonObject == null) return null;

        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String key = entry.getKey();

            if (entry.getValue().isJsonArray() &&
                    (key.equals("all") || key.equals("any") || key.equals("not"))) {

                return parseConditionGroup(key, entry.getValue().getAsJsonArray());
            }
        }

        return null;
    }


    static Condition parseConditionGroup(String type, JsonArray jsonArray) {
        if (jsonArray == null) return null;

        List<Condition> conditions = new ArrayList<>();
        List<ConditionDefinition> conditionDefinitions = new ArrayList<>();

        for (JsonElement element : jsonArray) {
            if (!element.isJsonObject()) continue;

            JsonObject json = element.getAsJsonObject();

            if (json.has("all") || json.has("any") || json.has("not")) {
                for (String key : List.of("all", "any", "not")) {
                    if (json.has(key)) {
                        conditions.add(
                                parseConditionGroup(key, json.getAsJsonArray(key))
                        );
                    }
                }
                continue;
            }

            String conditionType = json.get("type").getAsString();
            ConditionDefinition definition =
                    ConditionTypeRegistry.parseDefinition(conditionType, json);

            conditionDefinitions.add(definition);
        }

        return switch (type) {
            case "all" -> new AllCondition(
                    conditions.toArray(new Condition[0]),
                    conditionDefinitions.toArray(new ConditionDefinition[0])
            );
            case "any" -> new AnyCondition(
                    conditions.toArray(new Condition[0]),
                    conditionDefinitions.toArray(new ConditionDefinition[0])
            );
            case "not" -> new NotCondition(
                    conditions.toArray(new Condition[0]),
                    conditionDefinitions.toArray(new ConditionDefinition[0])
            );
            default -> null;
        };
    }

}
