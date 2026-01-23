package org.example.npc.Interaction.quest.objectives.collect_item;

import com.google.gson.JsonObject;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinitionParser;

import java.util.Map;

import static org.example.util.Parser.parseItem;

public class CollectItemDefinitionParser implements ObjectiveDefinitionParser {

    @Override
    public ObjectiveDefinition parse(JsonObject json) {
        Map<String, Integer> items = (Map<String, Integer>) parseItem(json.get("items"));
        Map.Entry<String,Integer> entry = items.entrySet().iterator().next();
        if(items.size() > 1){
            throw new IllegalArgumentException("Collect Item Objective can only take 1 item. If you need more please use multiple objectives");
        }
        return new CollectItemDefinition(
                json.get("id").getAsString(),
                json.get("description").getAsString(),
                entry.getKey(),
                entry.getValue()
        );
    }
}