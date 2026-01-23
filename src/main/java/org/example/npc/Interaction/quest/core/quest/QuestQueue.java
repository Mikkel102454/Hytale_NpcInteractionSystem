package org.example.npc.Interaction.quest.core.quest;

import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.system.tick.TickingSystem;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.example.Main;

import java.util.ArrayList;
import java.util.List;

public class QuestQueue extends TickingSystem<EntityStore> {
    private static final List<Runnable> PENDING = new ArrayList<>();

    public QuestQueue() {}

    @Override
    public void tick(float v, int i, @NonNullDecl Store<EntityStore> store) {
        if (PENDING.isEmpty()) return;

        List<Runnable> toRun = new ArrayList<>(PENDING);
        PENDING.clear();

        for (Runnable action : toRun) {
            action.run();
        }
    }

    public static void defer(Runnable action) {
        PENDING.add(action);
    }
}
