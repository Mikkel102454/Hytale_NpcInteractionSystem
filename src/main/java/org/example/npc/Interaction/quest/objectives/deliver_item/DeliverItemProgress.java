package org.example.npc.Interaction.quest.objectives.deliver_item;

import com.google.gson.JsonObject;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgress;
import org.example.npc.Interaction.quest.core.phase.PhaseProgress;

import java.util.Map;
import java.util.UUID;

public class DeliverItemProgress extends ObjectiveProgress {
    public DeliverItemProgress(UUID uuid, ObjectiveDefinition objective, PhaseProgress phase) {
        super(uuid, objective, phase);
    }

    @Override
    public void start() {

    }

    @Override
    public Message toMessage(){
        return null;
    }

    @Override
    public JsonObject save() {
        return null;
    }

    @Override
    public void load(JsonObject data) {

    }
}
