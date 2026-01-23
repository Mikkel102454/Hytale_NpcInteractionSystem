package org.example.npc.Interaction.quest.core.reward;

import com.google.gson.JsonObject;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;

public interface RewardDefinitionParser {
    RewardDefinition parse(JsonObject json);
}
