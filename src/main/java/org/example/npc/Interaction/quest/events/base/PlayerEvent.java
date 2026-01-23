package org.example.npc.Interaction.quest.events.base;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

public interface PlayerEvent extends QuestEvent{
    Ref<EntityStore> getPlayerRef();
}