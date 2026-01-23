package org.example.npc.Interaction.quest.registry;

import com.google.gson.JsonObject;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinitionParser;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgress;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgressFactory;
import org.example.npc.Interaction.quest.core.phase.PhaseProgress;

import java.util.*;

public final class ObjectiveTypeRegistry {

    private static final Map<String, ObjectiveDefinitionParser> definitionParsers =
            new HashMap<>();

    private static final Map<Class<? extends ObjectiveDefinition>, ObjectiveProgressFactory> progressFactories = new HashMap<>();

    public static void register(String type, ObjectiveDefinitionParser parser,
                                Class<? extends ObjectiveDefinition> definitionClass,
                                ObjectiveProgressFactory progressFactory) {
        if (definitionParsers.containsKey(type) || progressFactories.containsKey(definitionClass)) {

            throw new IllegalStateException(
                    "Objective type already registered: " + type
            );
        }

        definitionParsers.put(type, parser);
        progressFactories.put(definitionClass, progressFactory);
    }

    public static ObjectiveDefinition parseDefinition(String type, JsonObject json) {
        ObjectiveDefinitionParser parser = definitionParsers.get(type);

        if (parser == null) {
            throw new IllegalArgumentException(
                    "No ObjectiveDefinitionParser registered for type: " + type
            );
        }

        return parser.parse(json);
    }

    public static Set<String> getAvailableTypes() {
        return Collections.unmodifiableSet(definitionParsers.keySet());
    }

    public static ObjectiveProgress createProgress(UUID uuid, ObjectiveDefinition definition, PhaseProgress phase) {
        ObjectiveProgressFactory factory =
                progressFactories.get(definition.getClass());

        if (factory == null) {
            throw new IllegalArgumentException(
                    "No ObjectiveProgressFactory registered for definition: "
                            + definition.getClass().getSimpleName()
            );
        }

        return factory.create(uuid, definition, phase);
    }
}
