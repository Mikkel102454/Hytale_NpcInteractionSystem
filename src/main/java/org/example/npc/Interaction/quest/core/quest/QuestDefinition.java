package org.example.npc.Interaction.quest.core.quest;

import org.example.npc.Interaction.quest.core.phase.PhaseDefinition;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;

public class QuestDefinition {
    String id;
    String prefixId;
    PhaseDefinition[] phaseDefinitions;
    String title;
    String description;

    RewardDefinition[] rewards;

    public QuestDefinition(String id, String prefixId, PhaseDefinition[] phaseDefinitions, RewardDefinition[] rewards, String title, String description) {
        this.id = id;
        this.prefixId = prefixId;
        this.phaseDefinitions = phaseDefinitions;
        this.title = title;
        this.description = description;
        this.rewards = rewards;
    }

    public String getPrefixId() {
        return prefixId;
    }

    public String getId() {
        return id;
    }

    public PhaseDefinition[] getPhases() {
        return phaseDefinitions;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public RewardDefinition[] getRewards() {
        return rewards;
    }
}
