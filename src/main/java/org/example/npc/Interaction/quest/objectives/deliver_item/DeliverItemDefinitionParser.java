package org.example.npc.Interaction.quest.objectives.deliver_item;

import com.google.gson.JsonObject;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinitionParser;

import java.util.Map;

import static org.example.util.Parser.parseItem;

public class DeliverItemDefinitionParser implements ObjectiveDefinitionParser {

    @Override
    public ObjectiveDefinition parse(JsonObject json) {
        Map<String, Integer> items = (Map<String, Integer>) parseItem(json.get("items"));

        return new DeliverItemDefinition(
                json.get("id").getAsString(),
                json.get("description").getAsString(),
                items
        );
    }
}