package org.example.npc.Interaction.quest.rewards.give_item;

import com.google.gson.JsonObject;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;
import org.example.npc.Interaction.quest.core.reward.RewardDefinitionParser;

import java.util.Map;

import static org.example.util.Parser.parseItem;

public class GiveItemDefinitionParser implements RewardDefinitionParser {

    @Override
    public RewardDefinition parse(JsonObject json) {
        Map<String, Integer> items = (Map<String, Integer>) parseItem(json.get("items"));

        return new GiveItemDefinition(
                items
        );
    }
}