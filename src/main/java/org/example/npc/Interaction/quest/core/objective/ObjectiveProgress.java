package org.example.npc.Interaction.quest.core.objective;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.quest.core.phase.PhaseProgress;

import java.util.UUID;

public abstract class ObjectiveProgress {
    private Ref<EntityStore> playerRef;
    protected UUID uuid;
    protected ObjectiveDefinition objective;
    protected PhaseProgress phase;
    private boolean completed;

    public ObjectiveProgress(UUID uuid, ObjectiveDefinition objective, PhaseProgress phase) {
        this.uuid = uuid;
        this.objective = objective;
        this.phase = phase;
    }

    protected Ref<EntityStore> getPlayerRef(){
        if(playerRef == null || !playerRef.isValid()){
            Universe universe = Universe.get();
            PlayerRef player = universe.getPlayer(uuid);
            if(player == null) return null;

            playerRef = player.getReference();
        };
        return playerRef;
    }

    public ObjectiveDefinition getObjective() {
        return objective;
    }

    public abstract void start();
    public abstract Message toMessage();

    public abstract JsonObject save();
    public abstract void load(JsonObject data);

    public boolean isCompleted() {
        return completed;
    }

    protected void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
