package org.example.npc.Interaction.quest.objectives.deliver_item;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgress;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgressFactory;
import org.example.npc.Interaction.quest.core.phase.PhaseProgress;

import java.util.UUID;

public class DeliverItemProgressFactory
        implements ObjectiveProgressFactory {

    @Override
    public ObjectiveProgress create(UUID uuid, ObjectiveDefinition definition, PhaseProgress phase) {
        return new DeliverItemProgress(
                uuid,
                definition,
                phase
        );
    }
}
