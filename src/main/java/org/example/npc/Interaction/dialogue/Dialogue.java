package org.example.npc.Interaction.dialogue;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.example.ui.DialogueGui;

public class Dialogue {
    String dialogId;
    String dialogPrefixId;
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

    public Dialogue(String dialogId, String dialogPrefixId, VoiceLine[] lines, DisplayType displayType, NotificationType notificationType, String startVoiceLineId){
        this.dialogId = dialogId;
        this.dialogPrefixId = dialogPrefixId;
        this.lines = lines;
        this.displayType = displayType;
        this.notificationType = notificationType;
        this.startVoiceLineId = startVoiceLineId;
    }


    public void startDialogue(Player player, DialogueInstance dialogueInstance){
        //Open dialogue ui
        DialogueGui dialogueGui = new DialogueGui(player.getPlayerRef(), CustomPageLifetime.CantClose);

        dialogueGui.updateDialogue(dialogueInstance.getCurrentVoiceLine().lines[0]);
        player.getPageManager().openCustomPage(player.getReference(), player.getReference().getStore(), dialogueGui);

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

    public String getDialogId() {
        return dialogId;
    }

    public String getDialogPrefixId() {
        return dialogPrefixId;
    }

    public NotificationType getNotificationType() {
        return notificationType;
    }

    public String getStartVoiceLineId() {
        return startVoiceLineId;
    }
}
