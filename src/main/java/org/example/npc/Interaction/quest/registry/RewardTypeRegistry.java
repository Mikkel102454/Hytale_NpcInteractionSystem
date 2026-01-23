package org.example.npc.Interaction.quest.registry;

import com.google.gson.JsonObject;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinitionParser;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgress;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgressFactory;
import org.example.npc.Interaction.quest.core.phase.PhaseProgress;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;
import org.example.npc.Interaction.quest.core.reward.RewardDefinitionFactory;
import org.example.npc.Interaction.quest.core.reward.RewardDefinitionParser;

import java.util.*;

public final class RewardTypeRegistry {

    private static final Map<String, RewardDefinitionParser> definitionParsers =
            new HashMap<>();

    public static void register(String type, RewardDefinitionParser parser) {
        if (definitionParsers.containsKey(type)) {

            throw new IllegalStateException(
                    "Reward type already registered: " + type
            );
        }

        definitionParsers.put(type, parser);
    }

    public static RewardDefinition parseDefinition(String type, JsonObject json) {
        RewardDefinitionParser parser = definitionParsers.get(type);

        if (parser == null) {
            throw new IllegalArgumentException(
                    "No RewardDefinitionParser registered for type: " + type
            );
        }

        return parser.parse(json);
    }

    public static Set<String> getAvailableTypes() {
        return Collections.unmodifiableSet(definitionParsers.keySet());
    }
}
