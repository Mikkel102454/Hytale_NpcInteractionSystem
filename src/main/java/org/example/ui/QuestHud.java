package org.example.ui;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.packets.interface_.CustomHud;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.protocol.packets.interface_.CustomUIEventBindingType;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.player.hud.CustomUIHud;
import com.hypixel.hytale.server.core.entity.entities.player.pages.InteractiveCustomUIPage;
import com.hypixel.hytale.server.core.ui.builder.EventData;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.ui.builder.UIEventBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.example.Main;
import org.example.npc.Interaction.dialogue.Choice;
import org.example.npc.Interaction.dialogue.DialogueManager;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgress;

import javax.annotation.Nonnull;

public class QuestHud extends CustomUIHud {
    Message title;
    int index;
    public QuestHud(@Nonnull PlayerRef playerRef, Message message) {
        super(playerRef);
        this.title = message;
    }

    @Override
    protected void build(@NonNullDecl UICommandBuilder uiCommandBuilder) {
        uiCommandBuilder.append("HUD/Quest/PhaseEntry.ui.ui");
        uiCommandBuilder.set("#ObjectiveTitle.Text", title);
    }

    public void updateObjective(int index, Message message) {
        UICommandBuilder uiCommandBuilder = new UICommandBuilder();
        String selector = "#Objectives[" + index + "]";

        uiCommandBuilder.set(selector + ".Text", message);
        this.update(false, uiCommandBuilder);
    }



    public void addObjective(Message message) {

        UICommandBuilder uiCommandBuilder = new UICommandBuilder();

        uiCommandBuilder.append(
                "#Objectives",
                "HUD/Quest/ObjectiveEntry.ui.ui"
        );

        String selector = "#Objectives[" + index + "]";
        uiCommandBuilder.set(selector + ".Text", message);

        index++;

        this.update(false, uiCommandBuilder);
    }
}
