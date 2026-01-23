package org.example.npc.Interaction.quest.loading;

import org.example.npc.Interaction.quest.objectives.collect_item.CollectItemDefinition;
import org.example.npc.Interaction.quest.objectives.collect_item.CollectItemDefinitionParser;
import org.example.npc.Interaction.quest.objectives.collect_item.CollectItemProgressFactory;
import org.example.npc.Interaction.quest.registry.ObjectiveTypeRegistry;
import org.example.npc.Interaction.quest.registry.RewardTypeRegistry;
import org.example.npc.Interaction.quest.rewards.give_item.GiveItemDefinitionParser;

public class QuestLoader {
    public static void setup(){
//        ObjectiveTypeRegistry.register(
//                "DELIVER_ITEM",
//                new DeliverItemDefinitionParser(),
//                DeliverItemDefinition.class,
//                new DeliverItemProgressFactory()
//        );
        ObjectiveTypeRegistry.register(
                "COLLECT_ITEM",
                new CollectItemDefinitionParser(),
                CollectItemDefinition.class,
                new CollectItemProgressFactory()
        );

        RewardTypeRegistry.register(
                "GIVE_ITEM",
                new GiveItemDefinitionParser()
        );
    }
}
