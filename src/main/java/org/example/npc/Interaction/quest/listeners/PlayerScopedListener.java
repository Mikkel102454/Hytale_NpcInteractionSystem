package org.example.npc.Interaction.quest.listeners;

import org.example.npc.Interaction.quest.core.objective.ObjectiveEventListener;
import org.example.npc.Interaction.quest.events.base.PlayerEvent;

public interface PlayerScopedListener<E extends PlayerEvent>
        extends ObjectiveEventListener<E> {
}
