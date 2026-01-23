package org.example.npc.Interaction.quest.core.objective;

import com.google.gson.JsonObject;

public interface ObjectiveDefinitionParser {
    ObjectiveDefinition parse(JsonObject json);
}
