package org.example;


import com.hypixel.hytale.component.AddReason;
import com.hypixel.hytale.component.Holder;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.math.vector.Vector3f;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.asset.type.model.config.Model;
import com.hypixel.hytale.server.core.asset.type.model.config.ModelAsset;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.command.system.exceptions.GeneralCommandException;
import com.hypixel.hytale.server.core.entity.UUIDComponent;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.entity.component.*;
import com.hypixel.hytale.server.core.modules.entity.tracker.NetworkId;
import com.hypixel.hytale.server.core.modules.interaction.Interactions;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.RootInteraction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.events.core.EventLoader;
import org.example.npc.Interaction.dialogue.loading.DialogueLoader;
import org.example.npc.Interaction.quest.QuestManager;
import org.example.npc.Interaction.quest.core.quest.QuestQueue;
import org.example.npc.Interaction.quest.loading.QuestLoader;
import org.example.npc.NPCManager;
import org.example.ui.QuestHud;
import org.example.ui.QuestPage;

import javax.annotation.Nonnull;
import java.awt.*;
import java.util.List;
import java.util.logging.Level;

public class Main extends JavaPlugin {

    public static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    public Main(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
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

        getCommandRegistry().registerCommand(new ExampleCommand());

        this.getEntityStoreRegistry().registerSystem(new QuestQueue());
        DialogueLoader.setup();
        QuestLoader.setup();
        EventLoader.loadEvents(this);
        NPCManager.LoadAllConfiguration();

        QuestManager.loadQuests();
        // Load Events
        getLogger().at(Level.INFO).log("NPCInteractionExample loaded!");
    }
    @Override
    protected void start() {
    }

    @Override
    protected void shutdown() {
        QuestManager.saveAllQuests();
    }

    // Main /example command collection
    class ExampleCommand extends AbstractCommandCollection {

        ExampleCommand() {
            super("test", "example.commands.desc");

            // Add subcommands
            this.addSubCommand(new SpawnCommand());
            this.addSubCommand(new PrintCommand());
        }

        class SpawnCommand extends AbstractPlayerCommand {

            private final RequiredArg<String> npcType;
            private final RequiredArg<String> npcNamespace;
            private final RequiredArg<String> npcUuid;

            SpawnCommand() {
                super("spawn", "commands.npcInteractionSystem.spawn.desc");
                this.npcType = this.withRequiredArg("npcType", "commands.npcInteractionSystem.spawn.arg.npcType", ArgTypes.STRING);
                this.npcNamespace = this.withRequiredArg("npcNamespace", "commands.npcInteractionSystem.spawn.arg.npcNamespace", ArgTypes.STRING);
                this.npcUuid = this.withRequiredArg("npcUuid", "commands.npcInteractionSystem.spawn.arg.npcUuid", ArgTypes.STRING);
            }

            @Override
            protected void execute(@Nonnull CommandContext context,
                                   @Nonnull Store<EntityStore> store,
                                   @Nonnull Ref<EntityStore> ref,
                                   @Nonnull PlayerRef playerRef,
                                   @Nonnull World world) {

                if(!context.isPlayer()){
                    context.sendMessage(Message.raw("Only a player can spawn npc's!").color(Color.RED));
                    return;
                }
                context.sendMessage(Message.raw("Trying to spawn npc at player location"));
                Player player = (Player) context.sender();

                if (!playerRef.isValid()) {
                    throw new GeneralCommandException(Message.raw("Error getting players position!").color(Color.RED));
                }

                TransformComponent transformComponent = store.getComponent(ref, TransformComponent.getComponentType());
                assert transformComponent != null;

                world.execute(() -> {
                    Holder<EntityStore> holder = EntityStore.REGISTRY.newHolder();

                    ModelAsset modelAsset = ModelAsset.getAssetMap().getAsset(npcType.get(context));
                    if(modelAsset == null){
                        player.sendMessage(Message.raw("Failed to find model named: " + npcType.get(context)).color(Color.RED));
                        return;
                    }
                    Model model = Model.createScaledModel(modelAsset, 1.0f);

                    Vector3d vector3d = transformComponent.getPosition().clone(); // position
                    Vector3f vector3f = transformComponent.getRotation().clone(); // rotation
                    TransformComponent transform = new TransformComponent(vector3d, vector3f);


                    holder.addComponent(TransformComponent.getComponentType(), transform);
                    holder.addComponent(PersistentModel.getComponentType(), new PersistentModel(model.toReference()));
                    holder.addComponent(ModelComponent.getComponentType(), new ModelComponent(model));
                    holder.addComponent(BoundingBox.getComponentType(), new BoundingBox(model.getBoundingBox()));
                    holder.addComponent(NetworkId.getComponentType(), new NetworkId(store.getExternalData().takeNextNetworkId()));
                    holder.addComponent(Interactions.getComponentType(), new Interactions()); // you need to add interactions here if you want your entity to be interactable

                    holder.ensureComponent(UUIDComponent.getComponentType());
                    holder.ensureComponent(Interactable.getComponentType()); // if you want your entity to be interactable

                    Ref<EntityStore> entityRef = store.addEntity(holder, AddReason.SPAWN);

                    Interactions interactionsComponent = holder.ensureAndGetComponent(Interactions.getComponentType());
                    interactionsComponent.setInteractionId(InteractionType.Use, "org.example:NpcInteractionSystem");



                    if(!NPCManager.addNpc(entityRef, npcNamespace.get(context), npcUuid.get(context))){
                        player.sendMessage(Message.translation("commands.error.npcInteractionSystem.spawn.unkownNamespace"));
                    }

                    player.sendMessage(Message.raw("Entity spawned!").color(Color.GREEN));
                });
            }
        }

        class PrintCommand extends AbstractPlayerCommand {

            PrintCommand() {
                super("test", "commands.npcInteractionSystem.print.desc");
            }

            @Override
            protected void execute(@Nonnull CommandContext context,
                                   @Nonnull Store<EntityStore> store,
                                   @Nonnull Ref<EntityStore> ref,
                                   @Nonnull PlayerRef playerRef,
                                   @Nonnull World world) {
                store.getComponent(ref, Player.getComponentType()).getPageManager().openCustomPage(ref,
                        store,
                        new QuestPage(
                                playerRef,
                                CustomPageLifetime.CanDismiss,
                                QuestPage.BindingData.CODEC,
                                store.getComponent(ref, UUIDComponent.getComponentType()).getUuid()
                        )
                );
            }
        }
    }
}

