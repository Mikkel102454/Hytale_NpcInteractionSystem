package org.example.events.events;

import com.hypixel.hytale.server.core.event.events.entity.LivingEntityInventoryChangeEvent;
import org.example.npc.Interaction.quest.events.dispatcher.ObjectiveEventDispatcher;

public class LivingEntityInventoryChange {
    public static void onLivingEntityInventoryChange(LivingEntityInventoryChangeEvent event){
        if(event.getEntity().getReference() == null) return;

        ObjectiveEventDispatcher.dispatch(new org.example.npc.Interaction.quest.events.living.LivingEntityInventoryChangeEvent(
                event.getEntity().getReference(),
                event
        ));
    }
}
