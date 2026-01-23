package org.example.npc.Interaction.dialogue.conditions.quest_state;

import com.google.gson.JsonObject;
import org.example.npc.Interaction.dialogue.core.condition.ConditionDefinition;
import org.example.npc.Interaction.dialogue.core.condition.ConditionDefinitionParser;
import org.example.npc.Interaction.quest.core.quest.QuestDefinition;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;
import org.example.npc.Interaction.quest.core.reward.RewardDefinitionParser;

import java.util.Map;

import static org.example.util.Parser.parseItem;

public class QuestStateDefinitionParser implements ConditionDefinitionParser {

    @Override
    public ConditionDefinition parse(JsonObject json) {
        String questId = (String) parseItem(json.get("quest"));
        String questState = (String) parseItem(json.get("state"));

        return new QuestStateDefinition(
                questId,
                questState
        );
    }
}