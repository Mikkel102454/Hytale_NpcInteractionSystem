package org.example.npc.Interaction.quest.objectives.deliver_item;

import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;

import java.util.Map;

public class DeliverItemDefinition extends ObjectiveDefinition {
    Map<String, Integer> items;
    public DeliverItemDefinition(String id, String description, Map<String, Integer> items) {
        super(id, description);
        this.items = items;
    }
}