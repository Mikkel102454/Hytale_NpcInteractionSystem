package org.example.npc.Interaction.dialogue.loading;

import org.example.npc.Interaction.dialogue.conditions.quest_state.QuestStateDefinitionParser;
import org.example.npc.Interaction.dialogue.registry.ConditionTypeRegistry;
import org.example.npc.Interaction.quest.objectives.collect_item.CollectItemDefinition;
import org.example.npc.Interaction.quest.objectives.collect_item.CollectItemDefinitionParser;
import org.example.npc.Interaction.quest.objectives.collect_item.CollectItemProgressFactory;
import org.example.npc.Interaction.quest.registry.ObjectiveTypeRegistry;
import org.example.npc.Interaction.quest.registry.RewardTypeRegistry;
import org.example.npc.Interaction.quest.rewards.give_item.GiveItemDefinitionParser;

public class DialogueLoader {
    public static void setup(){
        ConditionTypeRegistry.register(
                "QUEST_STATE",
                new QuestStateDefinitionParser()
        );
    }
}
