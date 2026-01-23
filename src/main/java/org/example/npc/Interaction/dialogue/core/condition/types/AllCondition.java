package org.example.npc.Interaction.dialogue.core.condition.types;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.dialogue.core.condition.Condition;
import org.example.npc.Interaction.dialogue.core.condition.ConditionDefinition;

public class AllCondition extends Condition {
    public AllCondition(Condition[] conditions, ConditionDefinition[] conditionDefinitions) {
        super(conditions, conditionDefinitions);
    }

    @Override
    public boolean check(Ref<EntityStore> playerRef, String uuid) {
        for(Condition condition : conditions){
            if(!condition.check(playerRef, uuid)) return false;
        }
        for(ConditionDefinition condition : conditionDefinitions){
            if(!condition.check(playerRef)) return false;
        }
        return true;
    }
}
