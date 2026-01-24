package org.example.util;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import java.util.UUID;

public class PlayerUtils {
    public static Ref<EntityStore> getPlayerRef(UUID uuid){
        Universe universe = Universe.get();
        PlayerRef player = universe.getPlayer(uuid);
        if(player == null) return null;

        return player.getReference();
    }

    public static Ref<EntityStore> getPlayerRef(UUID uuid, Ref<EntityStore> playerRef){
        if(playerRef == null || !playerRef.isValid()){
            Universe universe = Universe.get();
            PlayerRef player = universe.getPlayer(uuid);
            if(player == null) return null;

            playerRef = player.getReference();
        };
        return playerRef;
    }
}
