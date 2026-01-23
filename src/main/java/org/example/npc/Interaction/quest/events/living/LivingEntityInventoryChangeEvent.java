package org.example.npc.Interaction.quest.events.living;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.quest.events.base.GlobalEvent;
import org.example.npc.Interaction.quest.events.base.PlayerEvent;

public class LivingEntityInventoryChangeEvent implements PlayerEvent, GlobalEvent {
    private final Ref<EntityStore> playerRef;
    private final com.hypixel.hytale.server.core.event.events.entity.LivingEntityInventoryChangeEvent event;

    public LivingEntityInventoryChangeEvent(
            Ref<EntityStore> playerRef,
            com.hypixel.hytale.server.core.event.events.entity.LivingEntityInventoryChangeEvent event
    ) {
        this.playerRef = playerRef;
        this.event = event;
    }

    @Override
    public Ref<EntityStore> getPlayerRef() {
        return playerRef;
    }

    public com.hypixel.hytale.server.core.event.events.entity.LivingEntityInventoryChangeEvent getEvent() {
        return event;
    }
}
