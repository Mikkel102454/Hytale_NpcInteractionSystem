package org.example.npc.Interaction.quest.core.quest;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.bouncycastle.crypto.agreement.jpake.JPAKERound1Payload;
import org.example.Main;
import org.example.npc.Interaction.quest.QuestManager;
import org.example.npc.Interaction.quest.core.phase.PhaseDefinition;
import org.example.npc.Interaction.quest.core.phase.PhaseProgress;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;
import org.example.npc.Interaction.quest.rewards.give_item.GiveItemDefinition;
import org.example.util.PlayerUtils;

import java.util.UUID;

public class QuestProgress {
    UUID uuid;
    QuestDefinition quest;

    PhaseProgress currentPhase;
    int phaseIndex = 0;

    boolean started;
    boolean completed;

    Ref<EntityStore> playerRef;

    UUID questUuid;

    public QuestProgress(QuestDefinition quest, UUID uuid, UUID questUuid){
        this.quest = quest;
        this.uuid = uuid;
        this.questUuid = questUuid;
    }

    public void start(){
        if(started) return;
        started = true;
        questUuid = UUID.randomUUID();
        loadNextPhase();
    }

    public UUID getUuid() {
        return uuid;
    }

    public UUID getQuestUuid() {
        return questUuid;
    }

    public QuestDefinition getQuest() {
        return quest;
    }

    public PhaseProgress getCurrentPhase() {
        return currentPhase;
    }

    public void requestCompletePhase(){
        RewardDefinition[] rewards = currentPhase.getPhase().getRewards();

        for(RewardDefinition reward : rewards){
            GiveItemDefinition test = (GiveItemDefinition) reward;
            Main.LOGGER.atSevere().log("Give reward: " + test.getItems());
            reward.reward(PlayerUtils.getPlayerRef(uuid, playerRef));
        }

        loadNextPhase();
        QuestManager.saveQuest(this);
    }

    public void loadNextPhase(){
        if(phaseIndex >= quest.getPhases().length) {
            if(completed) return;
            completed = true;
            QuestManager.completeQuest(this);
            return;
        }

        PhaseDefinition phase = quest.getPhases()[phaseIndex];

        phaseIndex++;
        currentPhase = new PhaseProgress(phase, uuid, this);
        currentPhase.load();
        currentPhase.start();
    }

    public JsonObject save(){
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("current_phase_index", phaseIndex - 1);
        jsonObject.addProperty("quest_uuid", questUuid.toString());
        jsonObject.add("phase", currentPhase.save());

        return jsonObject;
    }

    public void load(JsonObject data){
        phaseIndex = data.get("current_phase_index").getAsInt();
        questUuid = UUID.fromString(data.get("quest_uuid").getAsString());

        PhaseDefinition phase = quest.getPhases()[phaseIndex];
        phaseIndex += 1;
        currentPhase = new PhaseProgress(phase, uuid, this);

        currentPhase.load(data.get("phase").getAsJsonObject());

        started = true;
    }
}
