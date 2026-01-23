package org.example.npc.Interaction.quest.objectives.collect_item;

import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;

import java.util.Map;

public class CollectItemDefinition extends ObjectiveDefinition {
    String itemId;
    int itemAmount;
    public CollectItemDefinition(String id, String description, String itemId, int itemAmount) {
        super(id, description);
        this.itemId = itemId;
        this.itemAmount = itemAmount;
    }

    public String getItemId() {
        return itemId;
    }

    public int getItemAmount() {
        return itemAmount;
    }
}