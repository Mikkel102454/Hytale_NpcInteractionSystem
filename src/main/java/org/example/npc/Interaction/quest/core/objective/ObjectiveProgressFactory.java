package org.example.npc.Interaction.quest.core.objective;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.quest.core.phase.PhaseProgress;

import java.util.UUID;

public interface ObjectiveProgressFactory {
    ObjectiveProgress create(
            UUID uuid,
            ObjectiveDefinition definition,
            PhaseProgress phase
    );
}
