package org.example.ui;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.Interaction;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.protocol.packets.interface_.CustomUIEventBindingType;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.player.hud.CustomUIHud;
import com.hypixel.hytale.server.core.entity.entities.player.pages.CustomUIPage;
import com.hypixel.hytale.server.core.entity.entities.player.pages.InteractiveCustomUIPage;
import com.hypixel.hytale.server.core.ui.builder.EventData;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.ui.builder.UIEventBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.example.Main;
import org.example.npc.Interaction.dialogue.DialogueManager;
import org.example.npc.Interaction.quest.QuestManager;
import org.example.npc.Interaction.quest.core.objective.ObjectiveProgress;
import org.example.npc.Interaction.quest.core.phase.PhaseDefinition;
import org.example.npc.Interaction.quest.core.phase.PhaseProgress;
import org.example.npc.Interaction.quest.core.quest.QuestProgress;
import org.example.npc.Interaction.quest.core.reward.RewardDefinition;

import javax.annotation.Nonnull;
import java.util.*;

public class QuestPage extends InteractiveCustomUIPage<QuestPage.BindingData> {
    QuestProgress[] questProgresses;

    List<String> types = new ArrayList<>();
    Map<String, Integer> typeIndex = new HashMap<>();

    UUID uuid;

    public QuestPage(@Nonnull PlayerRef playerRef, @Nonnull CustomPageLifetime lifetime, @Nonnull BuilderCodec<BindingData> eventDataCodec, UUID uuid) {
        super(playerRef, lifetime, eventDataCodec);
        this.uuid = uuid;

        questProgresses = QuestManager.getPlayerQuests(uuid);
    }


    @Override
    public void build(@Nonnull Ref<EntityStore> ref, @Nonnull UICommandBuilder uiCommandBuilder, @Nonnull UIEventBuilder uiEventBuilder, @Nonnull Store<EntityStore> store) {
        uiCommandBuilder.append("Pages/QuestPage/Quest.ui");

        for (int i = 0; i < questProgresses.length; i++) {
            int index = types.indexOf(questProgresses[i].getQuest().getPrefixId());
            if(index == -1){
                uiCommandBuilder.append(
                        "#SectionEntries",
                        "Pages/QuestPage/SectionEntry.ui"
                );
                types.add(questProgresses[i].getQuest().getPrefixId());
                typeIndex.put(questProgresses[i].getQuest().getPrefixId(), 0);

                index = types.indexOf(questProgresses[i].getQuest().getPrefixId());

                uiCommandBuilder.set("#SectionEntries[" + index + "] #SectionName.Text", questProgresses[i].getQuest().getPrefixId());

            }

            String selector = "#SectionEntries[" + index + "] #QuestEntries[" + typeIndex.get(questProgresses[i].getQuest().getPrefixId()) + "]";
            typeIndex.put(questProgresses[i].getQuest().getPrefixId(), typeIndex.get(questProgresses[i].getQuest().getPrefixId()) + 1);

            uiCommandBuilder.append(
                    "#SectionEntries[" + index + "] #QuestEntries",
                    "Pages/QuestPage/QuestEntry.ui"
            );
            uiCommandBuilder.set(selector + " #Text.Text", questProgresses[i].getQuest().getTitle());

            uiEventBuilder.addEventBinding(
                    CustomUIEventBindingType.Activating,
                    selector,
                    EventData.of("Id", questProgresses[i].getQuestUuid().toString()),
                    false
            );
        }

        if(questProgresses.length > 0) openQuest(questProgresses[0].getQuestUuid().toString());
    }

    @Override
    public void handleDataEvent(@Nonnull Ref<EntityStore> ref, @Nonnull Store<EntityStore> store, @Nonnull BindingData data) {
        super.handleDataEvent(ref, store, data);

        openQuest(data.id);
    }

    public void openQuest(String questUuid){
        QuestProgress quest = QuestManager.getPlayerQuest(uuid, UUID.fromString(questUuid));
        if(quest == null) return;

        UICommandBuilder uiCommandBuilder = new UICommandBuilder();

        uiCommandBuilder.clear("#Quest");
        uiCommandBuilder.append(
                "#Quest",
                "Pages/QuestPage/QuestEntry/Entry.ui"
        );

        uiCommandBuilder.set("#QuestTitle.Text", quest.getQuest().getTitle());
        uiCommandBuilder.set("#QuestDescription.Text", quest.getQuest().getDescription());

        for(int i = 0; i < quest.getQuest().getRewards().length; i++){
            RewardDefinition reward = quest.getQuest().getRewards()[i];
            String selector = "#Rewards[" + i + "]";

            uiCommandBuilder.append(
                    "#Rewards",
                    "Pages/QuestPage/QuestEntry/RewardEntry.ui"
            );

            uiCommandBuilder.set(selector + " #RewardTitle.Text", reward.toMessage());
        }

        for(int i = 0; i < quest.getQuest().getPhases().length; i++){
            PhaseDefinition phase = quest.getQuest().getPhases()[i];
            String selector = "#Phases[" + i + "]";

            uiCommandBuilder.append(
                    "#Phases",
                    "Pages/QuestPage/QuestEntry/PhaseEntry.ui"
            );

            uiCommandBuilder.set(selector + " #PhaseTitle.Text", phase.getTitle());

            if(quest.getCurrentPhase().getPhase().equals(phase)){
                for(int j = 0; j < phase.getObjectives().length; j++){
                    ObjectiveProgress objective = quest.getCurrentPhase().getProgresses()[i];
                    String objectiveSelector = selector + " #Objectives[" + j + "]";

                    uiCommandBuilder.append(
                            "#Objectives",
                            "Pages/QuestPage/QuestEntry/ObjectiveEntry.ui"
                    );

                    uiCommandBuilder.set(objectiveSelector + " #ObjectiveTitle.Text", objective.toMessage());
                }
                if(phase.getRewards().length > 0){
                    for(int j = 0; j < phase.getRewards().length; j++){
                        RewardDefinition reward = quest.getCurrentPhase().getPhase().getRewards()[i];
                        String rewardSelector = selector + " #Rewards[" + j + "]";

                        uiCommandBuilder.append(
                                selector + " #Rewards",
                                "Pages/QuestPage/QuestEntry/RewardEntry.ui"
                        );

                        uiCommandBuilder.set(rewardSelector + " #RewardTitle.Text", reward.toMessage());
                    }
                }
                else {
                    uiCommandBuilder.remove("RewardParent");
                }
            }
            else {
                uiCommandBuilder.clear(selector + " #PhaseInfo");
            }
        }

        sendUpdate(uiCommandBuilder, false);

    }

    public static class BindingData {

        public String id;

        public BindingData() {}

        public static final BuilderCodec<QuestPage.BindingData> CODEC =
                BuilderCodec.builder(QuestPage.BindingData.class, QuestPage.BindingData::new)
                        .addField(
                                new KeyedCodec<>("Id", Codec.STRING),
                                (data, value) -> data.id = value,
                                data -> data.id
                        )
                        .build();
    }
}
