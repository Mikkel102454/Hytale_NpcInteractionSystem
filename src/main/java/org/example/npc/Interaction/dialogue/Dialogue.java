package org.example.npc.Interaction.dialogue;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.ui.DialogueGui;

public class Dialogue {
    String id;
    String PrefixId;
    VoiceLine[] lines;

    public enum DisplayType {
        INSTANT,
        LINEAR
    }
    DisplayType displayType;

    public enum NotificationType {
        INSTANT,
        END
    }
    NotificationType notificationType;

    String startVoiceLineId;

    public Dialogue(String id, String PrefixId, VoiceLine[] lines, DisplayType displayType, NotificationType notificationType, String startVoiceLineId){
        this.id = id;
        this.PrefixId = PrefixId;
        this.lines = lines;
        this.displayType = displayType;
        this.notificationType = notificationType;
        this.startVoiceLineId = startVoiceLineId;
    }


    public void startDialogue(Ref<EntityStore> playerRef, DialogueInstance dialogueInstance){
        Store<EntityStore> store = playerRef.getStore();

        Player player = store.getComponent(playerRef, Player.getComponentType());
        PlayerRef playerReference = store.getComponent(playerRef, PlayerRef.getComponentType());

        assert playerReference != null && player != null;

        //Open dialogue ui
        DialogueGui dialogueGui = new DialogueGui(playerReference, CustomPageLifetime.CantClose);

        dialogueGui.updateDialogue(dialogueInstance.getCurrentVoiceLine().lines[0]);
        player.getPageManager().openCustomPage(playerRef, store, dialogueGui);

        player.sendMessage(Message.translation("Started dialogue"));
    }

    public VoiceLine[] getLines() {
        return lines;
    }

    public DisplayType getDisplayType() {
        return displayType;
    }

    public void BeginDialogue(Ref<EntityStore> playerRef) {

    }

    public String getId() {
        return id;
    }

    public String getPrefixId() {
        return PrefixId;
    }

    public NotificationType getNotificationType() {
        return notificationType;
    }

    public String getStartVoiceLineId() {
        return startVoiceLineId;
    }
}
