package org.example.npc.Interaction.quest.core.objective;

import org.example.npc.Interaction.quest.events.base.QuestEvent;

public interface ObjectiveEventListener<E extends QuestEvent> {
    void onEvent(E event);
}