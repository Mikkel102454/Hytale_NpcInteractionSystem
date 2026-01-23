package org.example.npc.Interaction.quest.events.dispatcher;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.entity.UUIDComponent;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.Main;
import org.example.npc.Interaction.quest.QuestManager;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgress;
import org.example.npc.Interaction.quest.events.base.GlobalEvent;
import org.example.npc.Interaction.quest.events.base.PlayerEvent;
import org.example.npc.Interaction.quest.events.base.QuestEvent;
import org.example.npc.Interaction.quest.listeners.GlobalScopedListener;
import org.example.npc.Interaction.quest.listeners.PlayerScopedListener;

import java.util.List;

public final class ObjectiveEventDispatcher {

    private ObjectiveEventDispatcher() {}

    public static void dispatch(QuestEvent event) {
        if (event instanceof PlayerEvent playerEvent) {
            dispatchPlayerEvent(playerEvent);
        }

        if (event instanceof GlobalEvent) {
            dispatchGlobalEvent(event);
        }
    }

    private static void dispatchPlayerEvent(PlayerEvent event) {
        Ref<EntityStore> playerRef = event.getPlayerRef();

        List<ObjectiveProgress> playerObjectives =
                QuestManager.getActiveObjectives(playerRef.getStore().getComponent(playerRef, UUIDComponent.getComponentType()).getUuid());

        for (ObjectiveProgress progress : playerObjectives) {
            if (progress instanceof PlayerScopedListener<?> listener) {
                dispatchIfCompatible(listener, event);
            }
        }
    }

    private static void dispatchGlobalEvent(QuestEvent event) {
        List<ObjectiveProgress> allObjectives =
                QuestManager.getActiveObjectives();

        for (ObjectiveProgress progress : allObjectives) {
            if (progress instanceof GlobalScopedListener<?> listener) {
                dispatchIfCompatible(listener, event);
            }
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends QuestEvent> void dispatchIfCompatible(Object listener, QuestEvent event) {
        try {
            ((org.example.npc.Interaction.quest.core.objective.ObjectiveEventListener<E>) listener)
                    .onEvent((E) event);
        } catch (ClassCastException ignored) {
            Main.LOGGER.atWarning().log("Quest event dispatcher does not support this event");
        }
    }
}
