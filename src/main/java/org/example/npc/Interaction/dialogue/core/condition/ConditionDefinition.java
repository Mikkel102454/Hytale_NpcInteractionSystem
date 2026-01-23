package org.example.npc.Interaction.dialogue.core.condition;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

public abstract class ConditionDefinition {

    public ConditionDefinition() {
    }

    public abstract boolean check(Ref<EntityStore> playerRef);
}
