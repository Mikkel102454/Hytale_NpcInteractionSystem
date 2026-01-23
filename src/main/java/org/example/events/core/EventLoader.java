package org.example.events.core;

import com.hypixel.hytale.server.core.event.events.entity.LivingEntityInventoryChangeEvent;
import org.example.Main;
import org.example.events.events.LivingEntityInventoryChange;

public class EventLoader {
    public static void loadEvents(Main main){
        main.getEventRegistry().registerGlobal(LivingEntityInventoryChangeEvent.class, LivingEntityInventoryChange::onLivingEntityInventoryChange);
    }
}
