package org.example.npc.Interaction.quest;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.SoundCategory;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.asset.type.soundevent.config.SoundEvent;
import com.hypixel.hytale.server.core.entity.UUIDComponent;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.reference.PersistentRef;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.SoundUtil;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.EventTitleUtil;
import org.example.Main;
import org.example.files.SaveFile;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgress;
import org.example.npc.Interaction.quest.core.quest.QuestDefinition;
import org.example.npc.Interaction.quest.core.quest.QuestProgress;
import org.example.npc.Interaction.quest.core.quest.QuestQueue;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;
import org.example.npc.NPCManager;

import java.awt.*;
import java.util.*;
import java.util.List;

public class QuestManager {
    static Map<UUID, List<QuestProgress>> activeQuests = new HashMap<>();
    private static final Map<UUID, List<ObjectiveProgress>> activeObjectives =
            new HashMap<>();


    public static void startQuest(QuestDefinition questDefinition, Ref<EntityStore> playerRef){
        Store<EntityStore> store = playerRef.getStore();
        Player player = store.getComponent(playerRef, Player.getComponentType());
        assert player != null;
        UUIDComponent uuidComponent = playerRef.getStore().getComponent(playerRef, UUIDComponent.getComponentType());

        if(hasQuest(questDefinition.getId(), uuidComponent.getUuid())) {
            player.sendMessage(Message.translation("You already have this quest active!").color(Color.red));
            return;
        }

        QuestProgress questProgress = new QuestProgress(
            questDefinition,
            uuidComponent.getUuid(),
            null
        );

        activeQuests
            .computeIfAbsent(uuidComponent.getUuid(), _ -> new ArrayList<>())
            .add(questProgress);

        PlayerRef playerReference = store.getComponent(playerRef, PlayerRef.getComponentType());
        assert playerReference != null;

        int index = SoundEvent.getAssetMap().getIndex("SFX_Discovery_Z1_Short");
        player.getWorld().execute(() -> {
            SoundUtil.playSoundEvent2d(playerRef, index, SoundCategory.SFX, store);
        });

        EventTitleUtil.showEventTitleToPlayer(playerReference, Message.translation(questDefinition.getTitle()), Message.translation(questDefinition.getDescription()), true);
        questProgress.start();

        saveQuest(questProgress);
    }

    public static void completeQuest(QuestProgress questProgress){
        Universe universe = Universe.get();
        PlayerRef ref = universe.getPlayer(questProgress.getUuid());
        if(ref == null) return;

        int index = SoundEvent.getAssetMap().getIndex("SFX_Discovery_Z1_Short");
        ref.getReference().getStore().getComponent(ref.getReference(), Player.getComponentType()).getWorld().execute(() -> {
            SoundUtil.playSoundEvent2d(ref.getReference(), index, SoundCategory.SFX, ref.getReference().getStore());
        });
        EventTitleUtil.showEventTitleToPlayer(ref,
                Message.translation("Quest Completed"), Message.translation(questProgress.getQuest().getTitle()), true);

        RewardDefinition[] rewards = questProgress.getQuest().getRewards();
        for(RewardDefinition reward : rewards){
            reward.reward(ref.getReference());
        }

        ref.sendMessage(Message.raw("Completed Quest"));

        List<QuestProgress> quests = activeQuests.get(questProgress.getUuid());

        quests.remove(questProgress);

        if (quests.isEmpty()) {
            activeQuests.remove(questProgress.getUuid());
        }

        forgetQuest(questProgress.getQuestUuid());
    }

    public static boolean hasQuest(String questId, UUID uuid){
        if(!activeQuests.containsKey(uuid)) return false;
        List<QuestProgress> questProgresses = activeQuests.get(uuid);
        for(QuestProgress questProgress : questProgresses){
            if (questProgress.getQuest().getId().equals(questId)) return true;
        }
        return false;
    }

    public static boolean hasAnyQuest(UUID uuid){
        return activeQuests.containsKey(uuid);
    }

    public static List<ObjectiveProgress> getActiveObjectives() {
        List<ObjectiveProgress> result = new ArrayList<>();

        for (List<ObjectiveProgress> objectives : activeObjectives.values()) {
            result.addAll(objectives);
        }

        return result;
    }

    public static List<ObjectiveProgress> getActiveObjectives(UUID uuid) {
        return activeObjectives.getOrDefault(
                uuid,
                Collections.emptyList()
        );
    }

    public static void addActiveObjective(UUID uuid, ObjectiveProgress objective) {
        activeObjectives
                .computeIfAbsent(uuid, k -> new ArrayList<>())
                .add(objective);
    }

    public static void removeActiveObjective(UUID uuid, ObjectiveProgress objective) {
        List<ObjectiveProgress> objectives = activeObjectives.get(uuid);

        if (objectives == null) {
            return;
        }

        objectives.remove(objective);

        if (objectives.isEmpty()) {
            activeObjectives.remove(uuid);
        }
    }

    static JsonArray quests;

    public static void loadQuests() {
        activeQuests.clear();
        quests = SaveFile.readQuestFile();

        for (JsonElement element : quests) {
            JsonObject obj = element.getAsJsonObject();

            UUID playerUuid = UUID.fromString(obj.get("uuid").getAsString());

            JsonObject questData = obj.getAsJsonObject("quest");

            QuestProgress progress = new QuestProgress(
                    NPCManager.getQuestFromId(obj.get("quest_id").getAsString()),
                    playerUuid,
                    UUID.fromString(questData.get("quest_uuid").getAsString())
            );
            progress.load(questData);

            activeQuests
                    .computeIfAbsent(playerUuid, k -> new ArrayList<>())
                    .add(progress);

            Main.LOGGER.atSevere().log(activeQuests.size() + "");
        }
    }

    public static void saveAllQuests(){
        quests = new JsonArray();
        for(Map.Entry<UUID, List<QuestProgress>> entry : activeQuests.entrySet()){
            for (QuestProgress questProgress : entry.getValue()){
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("quest_id", questProgress.getQuest().getPrefixId() + ":" + questProgress.getQuest().getId());
                jsonObject.addProperty("uuid", entry.getKey().toString());
                jsonObject.add("quest", questProgress.save());
                quests.add(jsonObject);
            }
        }
        SaveFile.saveQuestFile(quests);
    }

    public static void saveQuest(QuestProgress questProgress) {
        if (quests == null) {
            quests = new JsonArray();
        }

        String questUuid = questProgress.getQuestUuid().toString();

        for (int i = 0; i < quests.size(); i++) {
            JsonObject obj = quests.get(i).getAsJsonObject();
            if (obj.get("quest_uuid").getAsString().equals(questUuid)) {
                quests.remove(i);
                break;
            }
        }

        UUID owner = null;
        for (Map.Entry<UUID, List<QuestProgress>> entry : activeQuests.entrySet()) {
            if (entry.getValue().contains(questProgress)) {
                owner = entry.getKey();
                break;
            }
        }

        if (owner == null) return;

        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(
                "quest_id",
                questProgress.getQuest().getPrefixId() + ":" + questProgress.getQuest().getId()
        );
        jsonObject.addProperty("uuid", owner.toString());
        jsonObject.addProperty("quest_uuid", questUuid);
        jsonObject.add("quest", questProgress.save());

        quests.add(jsonObject);

        SaveFile.saveQuestFile(quests);
    }

    public static void forgetQuest(UUID questUuid) {
        if (quests == null) return;

        for (int i = 0; i < quests.size(); i++) {
            JsonObject obj = quests.get(i).getAsJsonObject();
            if (obj.get("quest").getAsJsonObject().get("quest_uuid").getAsString().equals(questUuid.toString())) {
                quests.remove(i);
                break;
            }
        }

        SaveFile.saveQuestFile(quests);
    }

    public static QuestProgress[] getPlayerQuests(UUID uuid){
        List<QuestProgress> quests = activeQuests.get(uuid);

        if(quests == null) return new QuestProgress[0];

        return quests.toArray(new QuestProgress[0]);
    }

    public static QuestProgress getPlayerQuest(UUID uuid, UUID questUuid){
        List<QuestProgress> quests = activeQuests.get(uuid);

        if(quests == null) return null;

        for(QuestProgress questProgress : quests){
            if(questProgress.getQuestUuid().equals(questUuid)) return questProgress;
        }
        return null;
    }
}
