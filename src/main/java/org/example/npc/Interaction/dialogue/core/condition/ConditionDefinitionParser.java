package org.example.npc.Interaction.dialogue.core.condition;

import com.google.gson.JsonObject;

public interface ConditionDefinitionParser {
    ConditionDefinition parse(JsonObject json);
}
