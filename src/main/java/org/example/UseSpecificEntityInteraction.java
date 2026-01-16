package org.example;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.protocol.InteractionState;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.NPCManager;
import org.example.npc.Npc;

import javax.annotation.Nonnull;

public class UseSpecificEntityInteraction extends SimpleInstantInteraction {

    public static final BuilderCodec<UseSpecificEntityInteraction> CODEC = ((BuilderCodec.Builder)BuilderCodec.builder(UseSpecificEntityInteraction.class, UseSpecificEntityInteraction::new, SimpleInstantInteraction.CODEC))
            .build();

    public UseSpecificEntityInteraction(String id) {
        super(id);
    }
    protected UseSpecificEntityInteraction() {}

    @Override
    protected void firstRun(@Nonnull InteractionType type, @Nonnull InteractionContext context, @Nonnull CooldownHandler cooldownHandler) {
        Ref<EntityStore> playerRef = context.getEntity();
        Ref<EntityStore> targetRef = context.getTargetEntity();
        CommandBuffer<EntityStore> commandBuffer = context.getCommandBuffer();

        if (targetRef == null) {
            context.getState().state = InteractionState.Failed;
            return;
        }

        Npc npc = NPCManager.getNpc(targetRef);
        if(npc == null) return;


        Player player = (Player) commandBuffer.getComponent(playerRef, Player.getComponentType());
        npc.interact(player);

        player.sendMessage(Message.raw("You interacted with the target!"));

    }
}
