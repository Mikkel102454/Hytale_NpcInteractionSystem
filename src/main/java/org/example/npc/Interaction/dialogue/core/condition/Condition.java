package org.example.npc.Interaction.dialogue.core.condition;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.dialogue.core.condition.types.AllCondition;
import org.example.npc.Interaction.dialogue.core.condition.types.AnyCondition;

public class Condition {
    protected Condition[] conditions;
    protected ConditionDefinition[] conditionDefinitions;

    public Condition(Condition[] conditions, ConditionDefinition[] conditionDefinitions) {
        this.conditions = conditions;
        this.conditionDefinitions = conditionDefinitions;
    }

    public boolean check(Ref<EntityStore> playerRef, String uuid){
        for(Condition condition : conditions){
            if (!condition.check(playerRef, uuid)) return false;
        }
        return true;
    }
}
