package org.example.npc.Interaction.quest.core.phase;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.hud.CustomUIHud;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.example.Main;
import org.example.npc.Interaction.quest.QuestManager;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgress;
import org.example.npc.Interaction.quest.core.quest.QuestProgress;
import org.example.npc.Interaction.quest.core.quest.QuestQueue;
import org.example.npc.Interaction.quest.registry.ObjectiveTypeRegistry;
import org.example.ui.QuestHud;

import java.util.UUID;

public class PhaseProgress {
    PhaseDefinition phase;
    UUID uuid;
    Ref<EntityStore> playerRef;

    ObjectiveProgress[] progresses;
    QuestProgress quest;

    QuestHud questHud;

    boolean completionQueued = false;

    public PhaseProgress(PhaseDefinition phase, UUID uuid, QuestProgress quest) {
        this.phase = phase;
        this.uuid = uuid;
        this.quest = quest;
    }

    public void load(){
        ObjectiveDefinition[] objectives = phase.getObjectives();

        progresses = new ObjectiveProgress[objectives.length];
        for(int i = 0; i < objectives.length; i++){
            ObjectiveProgress objectiveProgress =
                    ObjectiveTypeRegistry.createProgress(
                            uuid,
                            objectives[i],
                            this
                    );
            if (objectiveProgress == null) {
                throw new IllegalStateException(
                        "Failed to create ObjectiveProgress for objective: " + objectives[i]
                );
            }

            QuestManager.addActiveObjective(uuid, objectiveProgress);
            progresses[i] = objectiveProgress;
            objectiveProgress.start();
        }
    }

    public void start(){
        draw();
        tryCompletePhase();
    }

    private void tryCompletePhase() {
        if (questHud == null) return;

        Main.LOGGER.atSevere().log("try checking");
        Main.LOGGER.atSevere().log(progresses.length + "");

        for (ObjectiveProgress progress : progresses) {
            if (!progress.isCompleted()) return;
        }

        Main.LOGGER.atSevere().log("try completing");
        if(completionQueued) return;
        completionQueued = true;
        Main.LOGGER.atSevere().log("completing");

        QuestQueue.defer(() -> {
            erase();

            for (ObjectiveProgress progress : progresses) {
                QuestManager.removeActiveObjective(uuid, progress);
            }

            quest.requestCompletePhase();
        });
    }

    public void progressUpdated(ObjectiveProgress objective){
        if(questHud != null) drawUpdate(objective);
        tryCompletePhase();
    }

    private void draw(){
        // Is player online
        if(getPlayerRef() == null) return;

        PlayerRef ref = getPlayerRef().getStore().getComponent(getPlayerRef(), PlayerRef.getComponentType());
        if(ref == null) return;

        questHud = new QuestHud(
                ref,
                Message.translation(phase.description));

        Player player = getPlayerRef().getStore().getComponent(getPlayerRef(), Player.getComponentType());
        assert player != null;

        player.getHudManager().setCustomHud(ref, questHud);

        for(ObjectiveProgress objective : progresses){
            questHud.addObjective(objective.toMessage());
        }
    }

    public void erase(){
        // Is player online
        if(getPlayerRef() == null) return;

        PlayerRef ref = getPlayerRef().getStore().getComponent(getPlayerRef(), PlayerRef.getComponentType());
        if(ref == null) return;

        Player player = getPlayerRef().getStore().getComponent(getPlayerRef(), Player.getComponentType());
        assert player != null;

        player.getHudManager().setCustomHud(ref, new CustomUIHud(ref) {
            @Override
            protected void build(@NonNullDecl UICommandBuilder uiCommandBuilder) {

            }
        });
    }

    private void drawUpdate(ObjectiveProgress objective){
        for (int i = 0; i < progresses.length; i++) {
            if (progresses[i] == objective) {
                questHud.updateObjective(i, objective.toMessage());
                return;
            }
        }
    }

    public JsonObject save(){
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        for (ObjectiveProgress objectiveProgress : progresses){
            jsonArray.add(objectiveProgress.save());
        }

        jsonObject.add("objectives", jsonArray);

        return jsonObject;
    }

    public void load(JsonElement data){
        JsonArray array = data.getAsJsonObject().get("objectives").getAsJsonArray();

        ObjectiveDefinition[] objectives = phase.getObjectives();

        progresses = new ObjectiveProgress[objectives.length];

        for(int i = 0; i < objectives.length; i++){
            ObjectiveProgress objectiveProgress =
                    ObjectiveTypeRegistry.createProgress(
                            uuid,
                            objectives[i],
                            this
                    );
            if (objectiveProgress == null) {
                throw new IllegalStateException(
                        "Failed to create ObjectiveProgress for objective: " + objectives[i]
                );
            }

            objectiveProgress.load(array.get(i).getAsJsonObject());

            QuestManager.addActiveObjective(uuid, objectiveProgress);
            progresses[i] = objectiveProgress;
        }

        start();
    }

    public Ref<EntityStore> getPlayerRef(){
        if(playerRef == null || !playerRef.isValid()){
            Universe universe = Universe.get();
            PlayerRef player = universe.getPlayer(uuid);
            if(player == null) return null;

            playerRef = player.getReference();
        };
        return playerRef;
    }

    public PhaseDefinition getPhase() {
        return phase;
    }

    public UUID getUuid() {
        return uuid;
    }

    public ObjectiveProgress[] getProgresses() {
        return progresses;
    }
}
