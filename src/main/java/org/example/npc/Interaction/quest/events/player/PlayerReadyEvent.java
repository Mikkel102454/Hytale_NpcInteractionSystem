package org.example.npc.Interaction.quest.events.player;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.quest.events.base.PlayerEvent;

public class PlayerReadyEvent implements PlayerEvent {
    private final Ref<EntityStore> playerRef;

    public PlayerReadyEvent(
            Ref<EntityStore> playerRef
    ) {
        this.playerRef = playerRef;
    }

    @Override
    public Ref<EntityStore> getPlayerRef() {
        return playerRef;
    }
}
