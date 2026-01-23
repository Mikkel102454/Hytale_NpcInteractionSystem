package org.example.files;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.example.Main;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;
import org.example.npc.Interaction.quest.core.phase.PhaseDefinition;
import org.example.npc.Interaction.quest.core.quest.QuestDefinition;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;
import org.example.npc.Interaction.quest.registry.ObjectiveTypeRegistry;
import org.example.npc.Interaction.quest.registry.RewardTypeRegistry;
import org.example.util.FileUtils;

import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuestFile {
    public static QuestDefinition[] getAllQuests(String path) {
        List<QuestDefinition> questDefinitionList = new ArrayList<>();

        if (path == null) {
            path = FileUtils.QUEST_DIRECTORY_PATH;
        }

        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
            return new QuestDefinition[0];
        }

        File[] files = dir.listFiles();
        if (files == null) {
            return new QuestDefinition[0];
        }

        for (File file : files) {
            if (file.isDirectory()) {
                questDefinitionList.addAll(
                        Arrays.asList(getAllQuests(file.getAbsolutePath()))
                );
                continue;
            }

            if (!file.isFile()) {
                continue;
            }

            try (FileReader reader = new FileReader(file)) {
                JsonObject questJson = JsonParser
                        .parseReader(reader)
                        .getAsJsonObject();

                String id = questJson.get("id").getAsString();
                String title = questJson.get("title").getAsString();
                String description = questJson.get("description").getAsString();

                RewardDefinition[] rewardDefinitions = getRewards(questJson.get("rewards").getAsJsonArray()).toArray(new RewardDefinition[0]);
                PhaseDefinition[] phaseDefinitions = getPhases(questJson.get("phases").getAsJsonArray()).toArray(new PhaseDefinition[0]);

                QuestDefinition questDefinition = new QuestDefinition(
                        id,
                        file.getParentFile().getName(),
                        phaseDefinitions,
                        rewardDefinitions,
                        title,
                        description
                );
                questDefinitionList.add(questDefinition);
            } catch (Exception e) {
                Main.LOGGER.atSevere().log("Failed to load quest file: " + file.getAbsolutePath());
                e.printStackTrace();
            }
        }
        if(path.isEmpty()) Main.LOGGER.atInfo().log("Loaded " + questDefinitionList.toArray().length + " Quest Files");
        return questDefinitionList.toArray(new QuestDefinition[0]);
    }

    static List<PhaseDefinition> getPhases(JsonArray phaseJsonArray){
        List<PhaseDefinition> phaseDefinitions = new ArrayList<>();

        for(JsonElement jsonElement : phaseJsonArray){
            if(!jsonElement.isJsonObject()) continue;
            JsonObject phaseJson = jsonElement.getAsJsonObject();

            String id = phaseJson.get("id").getAsString();
            String title = phaseJson.get("title").getAsString();
            String description = phaseJson.get("description").getAsString();

            RewardDefinition[] rewardDefinitions = getRewards(phaseJson.get("rewards").getAsJsonArray()).toArray(new RewardDefinition[0]);
            ObjectiveDefinition[] objectiveDefinitions = getObjectives(phaseJson.get("objectives").getAsJsonArray()).toArray(new ObjectiveDefinition[0]);

            PhaseDefinition phaseDefinition = new PhaseDefinition(
                    id,
                    objectiveDefinitions,
                    rewardDefinitions,
                    title,
                    description
            );
            phaseDefinitions.add(phaseDefinition);
        }

        return phaseDefinitions;
    }
    static List<ObjectiveDefinition> getObjectives(JsonArray objectJsonArray){
        List<ObjectiveDefinition> objectiveDefinitions = new ArrayList<>();

        for(JsonElement jsonElement : objectJsonArray){
            if(!jsonElement.isJsonObject()) continue;
            JsonObject json = jsonElement.getAsJsonObject();

            ObjectiveDefinition def = ObjectiveTypeRegistry.parseDefinition(json.get("type").getAsString(), json);

            objectiveDefinitions.add(def);
        }

        return objectiveDefinitions;
    }

    static List<RewardDefinition> getRewards(JsonArray objectJsonArray){
        if(objectJsonArray == null || !objectJsonArray.isJsonArray()) return new ArrayList<>();

        List<RewardDefinition> rewardDefinitions = new ArrayList<>();

        for(JsonElement jsonElement : objectJsonArray){
            if(!jsonElement.isJsonObject()) continue;
            JsonObject json = jsonElement.getAsJsonObject();

            RewardDefinition def = RewardTypeRegistry.parseDefinition(json.get("type").getAsString(), json);

            rewardDefinitions.add(def);
        }

        return rewardDefinitions;
    }
}
