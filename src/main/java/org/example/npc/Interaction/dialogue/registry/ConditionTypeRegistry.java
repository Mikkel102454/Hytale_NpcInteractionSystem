package org.example.npc.Interaction.dialogue.registry;

import com.google.gson.JsonObject;
import org.example.npc.Interaction.dialogue.core.condition.ConditionDefinition;
import org.example.npc.Interaction.dialogue.core.condition.ConditionDefinitionParser;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;
import org.example.npc.Interaction.quest.core.reward.RewardDefinitionFactory;
import org.example.npc.Interaction.quest.core.reward.RewardDefinitionParser;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public final class ConditionTypeRegistry {

    private static final Map<String, ConditionDefinitionParser> definitionParsers =
            new HashMap<>();

    public static void register(String type, ConditionDefinitionParser parser) {
        if (definitionParsers.containsKey(type)) {

            throw new IllegalStateException(
                    "Condition type already registered: " + type
            );
        }

        definitionParsers.put(type, parser);
    }

    public static ConditionDefinition parseDefinition(String type, JsonObject json) {
        ConditionDefinitionParser parser = definitionParsers.get(type);

        if (parser == null) {
            throw new IllegalArgumentException(
                    "No ConditionDefinitionParser registered for type: " + type
            );
        }

        return parser.parse(json);
    }

    public static Set<String> getAvailableTypes() {
        return Collections.unmodifiableSet(definitionParsers.keySet());
    }
}
