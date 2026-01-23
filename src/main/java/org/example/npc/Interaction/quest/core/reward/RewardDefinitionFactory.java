package org.example.npc.Interaction.quest.core.reward;

import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;
import org.example.npc.Interaction.quest.core.phase.PhaseProgress;

import java.util.Map;
import java.util.UUID;

public interface RewardDefinitionFactory {
    RewardDefinition create(
    );
}
