package org.example.npc.Interaction.quest.rewards.give_item;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.inventory.transaction.ItemStackSlotTransaction;
import com.hypixel.hytale.server.core.inventory.transaction.ItemStackTransaction;
import com.hypixel.hytale.server.core.inventory.transaction.ListTransaction;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GiveItemDefinition extends RewardDefinition {
    Map<String, Integer> items;
    public GiveItemDefinition(Map<String, Integer> items) {
        this.items = items;
    }

    public Map<String, Integer> getItems() {
        return items;
    }

    @Override
    public void reward(Ref<EntityStore> playerRef){
        Player player = playerRef.getStore().getComponent(playerRef, Player.getComponentType());
        List<ItemStack> itemStacks = new ArrayList<>();
        for(Map.Entry<String, Integer> entry : items.entrySet()){
            itemStacks.add(new ItemStack(entry.getKey(), entry.getValue()));
        }

        ListTransaction<ItemStackTransaction> addAllTx = player.getInventory()
                .getCombinedBackpackStorageHotbar().addItemStacks(itemStacks);
    }

    @Override
    public Message toMessage() {
        String message = "";
        for(Map.Entry<String, Integer> entry : items.entrySet()){
            message += entry.getValue().toString() + "x " + entry.getKey();
        }
        return Message.translation(message);
    }
}