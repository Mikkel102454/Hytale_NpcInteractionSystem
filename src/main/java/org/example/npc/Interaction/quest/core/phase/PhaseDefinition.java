package org.example.npc.Interaction.quest.core.phase;

import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;

public class PhaseDefinition {
    String id;
    ObjectiveDefinition[] objectiveDefinitions;
    String title;
    String description;
    RewardDefinition[] rewards;

    public PhaseDefinition(String id, ObjectiveDefinition[] objectiveDefinitions, RewardDefinition[] rewards, String title, String description) {
        this.id = id;
        this.objectiveDefinitions = objectiveDefinitions;
        this.title = title;
        this.description = description;
        this.rewards = rewards;
    }

    public String getId() {
        return id;
    }

    public ObjectiveDefinition[] getObjectives() {
        return objectiveDefinitions;
    }

    public String getTitle() {
        return title;
    }

    public RewardDefinition[] getRewards() {
        return rewards;
    }
}
