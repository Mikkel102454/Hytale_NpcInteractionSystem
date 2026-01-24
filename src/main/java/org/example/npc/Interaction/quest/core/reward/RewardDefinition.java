package org.example.npc.Interaction.quest.core.reward;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;
import org.example.npc.Interaction.quest.core.phase.PhaseProgress;

import java.util.UUID;

public abstract class RewardDefinition {

    public RewardDefinition() {
    }

    public abstract void reward(Ref<EntityStore> playerRef);
    public abstract Message toMessage();
}
