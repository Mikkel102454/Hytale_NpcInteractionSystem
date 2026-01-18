package org.example.ui;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.protocol.packets.interface_.CustomUIEventBindingType;
import com.hypixel.hytale.server.core.Message;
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

import javax.annotation.Nonnull;

public class DialogueGui extends InteractiveCustomUIPage<DialogueGui.BindingData> {
    public DialogueGui(@Nonnull PlayerRef playerRef, @Nonnull CustomPageLifetime lifetime) {
        super(playerRef, lifetime, BindingData.CODEC);
    }
    @Override
    public void build(@NonNullDecl Ref<EntityStore> ref, @NonNullDecl UICommandBuilder uiCommandBuilder, @NonNullDecl UIEventBuilder uiEventBuilder, @NonNullDecl Store<EntityStore> store) {
        uiCommandBuilder.append("Gui/DialogueUI.ui");

        uiEventBuilder.addEventBinding(CustomUIEventBindingType.Activating, "#Continue", EventData.of("Option", "-1"), false);
    }
    @Override
    public void handleDataEvent(@Nonnull Ref<EntityStore> ref, @Nonnull Store<EntityStore> store, @Nonnull BindingData data) {
        super.handleDataEvent(ref, store, data);

        int option = -1;
        try {
            option = Integer.parseInt(data.option);
        } catch (Exception e){
            Main.LOGGER.atWarning().log(e.getMessage());
        }
        DialogueManager.interactWithDialogue(ref, option, this);
    }

    public void updateDialogue(String newDialogue) {
        UICommandBuilder uiCommandBuilder = new UICommandBuilder();
        uiCommandBuilder.set("#DialogueText.Text", Message.translation(newDialogue));
        sendUpdate(uiCommandBuilder, false);
    }

    public void updateChoices(Choice[] choices) {
        UICommandBuilder uiCommandBuilder = new UICommandBuilder();
        UIEventBuilder uiEventBuilder = new UIEventBuilder();

        uiCommandBuilder.clear("#Options");

        uiCommandBuilder.appendInline(
                "#Options",
                "Group { LayoutMode: Top; Anchor: (Top: 30, Width: 660); }"
        );

        for (int i = 0; i < choices.length; i++) {
            uiCommandBuilder.append(
                    "#Options",
                    "Gui/DialogueOptionEntry.ui"
            );
            //uiCommandBuilder.set(
            //        "#Options[" + i + "].@Text",
            //        Message.translation(choices[i].getText())
            //);

            uiEventBuilder.addEventBinding(
                    CustomUIEventBindingType.Activating,
                    "#Options[" + i + "]",
                    EventData.of("Option", String.valueOf(i)),
                    false
            );
        }

        sendUpdate(uiCommandBuilder, uiEventBuilder, false);
    }

    public static class BindingData {

        public String option;

        public BindingData() {
            this.option = "-1";
        }

        public static final BuilderCodec<BindingData> CODEC =
                BuilderCodec.builder(BindingData.class, BindingData::new)
                        .addField(
                                new KeyedCodec<>("Option", Codec.STRING),
                                (data, value) -> data.option = value,
                                data -> data.option
                        )
                        .build();
    }



}
