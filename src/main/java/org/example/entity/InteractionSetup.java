package org.example.entity;

import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.RootInteraction;

import java.util.List;

public class InteractionSetup {
    public static void setup() {
        // Root ID (this is what the entity references)
        final String ROOT_ID = "org.example:NpcInteractionSystem";

        // Leaf interaction ID
        final String USE_ID = "org.example:NpcInteractionSystem:UseSpecific";

        // Register leaf interaction codec
        Interaction.CODEC.register(
                USE_ID,
                UseSpecificEntityInteraction.class,
                UseSpecificEntityInteraction.CODEC
        );

        // Load leaf interaction asset
        Interaction.getAssetStore().loadAssets(
                "org.example:NpcInteractionSystem",
                List.of(new UseSpecificEntityInteraction(USE_ID))
        );

        // Load root interaction asset
        RootInteraction.getAssetStore().loadAssets(
                "org.example:NpcInteractionSystem",
                List.of(new RootInteraction(
                        ROOT_ID,
                        new String[] { USE_ID }
                ))
        );
    }
}
