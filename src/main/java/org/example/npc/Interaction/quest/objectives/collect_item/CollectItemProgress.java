package org.example.npc.Interaction.quest.objectives.collect_item;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.asset.type.item.config.Item;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.Inventory;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.inventory.container.CombinedItemContainer;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.Main;
import org.example.npc.Interaction.quest.core.objective.ObjectiveDefinition;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgress;
import org.example.npc.Interaction.quest.core.phase.PhaseProgress;
import org.example.npc.Interaction.quest.events.living.LivingEntityInventoryChangeEvent;
import org.example.npc.Interaction.quest.events.player.PlayerReadyEvent;
import org.example.npc.Interaction.quest.listeners.PlayerScopedListener;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CollectItemProgress extends ObjectiveProgress implements PlayerScopedListener<LivingEntityInventoryChangeEvent> {
    CollectItemDefinition objective;
    int items = 0;

    public CollectItemProgress(UUID uuid, ObjectiveDefinition objective, PhaseProgress phase) {
        super(uuid, objective, phase);
        this.objective = (CollectItemDefinition) objective;
    }

    @Override
    public void start() {
        checkInventory();
    }

    @Override
    public void onEvent(LivingEntityInventoryChangeEvent event){
        checkInventory();
    }

    public void checkInventory(){
        // Is player online
        if(getPlayerRef() == null) return;

        Player player = getPlayerRef().getStore().getComponent(getPlayerRef(), Player.getComponentType());

        CombinedItemContainer combined = player.getInventory().getCombinedEverything();

        int total = 0;

        for(int i = 0; i < combined.getContainersSize(); i++){

            for(short j = 0; j < combined.getContainer(i).getCapacity(); j++){
                ItemStack item = combined.getContainer(i).getItemStack(j);
                if(item == null) continue;

                if(item.getItemId().equals(objective.getItemId())) total += item.getQuantity();
            }
        }
        items = total;
        if(items > objective.getItemAmount()) items = objective.getItemAmount();

        setCompleted(items >= objective.getItemAmount());
        phase.progressUpdated(this);
    }

    @Override
    public Message toMessage(){
        return Message.translation(
            objective.getDescription()
            .replaceAll("%has%", String.valueOf(items))
            .replaceAll("%need%", String.valueOf(objective.itemAmount))
        );
    }

    @Override
    public JsonObject save() {
        JsonObject object = new JsonObject();
        object.addProperty("items", items);
        return object;
    }

    @Override
    public void load(JsonObject data) {
        items = data.getAsJsonObject().get("items").getAsInt();
    }
}
