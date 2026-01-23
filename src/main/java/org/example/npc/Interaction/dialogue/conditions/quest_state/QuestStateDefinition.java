package org.example.npc.Interaction.dialogue.conditions.quest_state;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.inventory.transaction.ItemStackSlotTransaction;
import com.hypixel.hytale.server.core.inventory.transaction.ItemStackTransaction;
import com.hypixel.hytale.server.core.inventory.transaction.ListTransaction;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.dialogue.core.condition.ConditionDefinition;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class QuestStateDefinition extends ConditionDefinition {
    String questId;
    String questState;

    public QuestStateDefinition(String questId, String questState) {
        this.questId = questId;
        this.questState = questState;
    }

    @Override
    public boolean check(Ref<EntityStore> playerRef) {
        return false;
    }
}