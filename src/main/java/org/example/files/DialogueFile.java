package org.example.files;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.example.Main;
import org.example.npc.Interaction.dialogue.Choice;
import org.example.npc.Interaction.dialogue.Dialogue;
import org.example.npc.Interaction.dialogue.VoiceLine;
import org.example.util.FileUtils;

import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class DialogueFile {

    public static Dialogue[] getAllDialogues(String path) {
        List<Dialogue> dialogueList = new ArrayList<>();

        if (path == null) {
            path = FileUtils.DIALOGUE_DIRECTORY_PATH;
        }

        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
            return new Dialogue[0];
        }

        File[] files = dir.listFiles();
        if (files == null) {
            return new Dialogue[0];
        }

        for (File file : files) {
            if (file.isDirectory()) {
                dialogueList.addAll(
                        Arrays.asList(getAllDialogues(file.getAbsolutePath()))
                );
                continue;
            }

            if (!file.isFile()) {
                continue;
            }

            try (FileReader reader = new FileReader(file)) {
                JsonObject dialogueJson = JsonParser
                        .parseReader(reader)
                        .getAsJsonObject();

                String id = dialogueJson.get("id").getAsString();
                String startNodeId = dialogueJson.get("start").getAsString();
                JsonObject nodes = dialogueJson.getAsJsonObject("nodes");

                VoiceLine[] voiceLines = getVoiceLines(nodes)
                        .toArray(new VoiceLine[0]);

                Dialogue dialogue = new Dialogue(
                        id,
                        file.getParentFile().getName(),
                        voiceLines,
                        Dialogue.DisplayType.INSTANT,
                        Dialogue.NotificationType.END,
                        startNodeId
                );

                dialogueList.add(dialogue);

            } catch (Exception e) {
                Main.LOGGER.atSevere().log("Failed to load dialogue file: " + file.getAbsolutePath());
                e.printStackTrace();
            }
        }

        if(path.isEmpty()) Main.LOGGER.atInfo().log("Loaded " + dialogueList.toArray().length + " Dialogue Files");
        return dialogueList.toArray(new Dialogue[0]);
    }

    public static List<VoiceLine> getVoiceLines(JsonObject voiceLines) {
        List<VoiceLine> voiceLineList = new ArrayList<>();

        if (voiceLines == null) {
            return voiceLineList;
        }

        for (Map.Entry<String, JsonElement> entry : voiceLines.entrySet()) {
            if (!entry.getValue().isJsonObject()) {
                continue;
            }

            JsonObject jsonObject = entry.getValue().getAsJsonObject();

            if (!jsonObject.has("text")) {
                continue;
            }

            JsonArray textArray = jsonObject.getAsJsonArray("text");
            String[] lines = new String[textArray.size()];

            for (int i = 0; i < textArray.size(); i++) {
                lines[i] = textArray.get(i).getAsString();
            }

            List<Choice> choicesList = new ArrayList<>();

            if (jsonObject.has("choices")) {
                JsonArray choices = jsonObject.getAsJsonArray("choices");

                for (JsonElement element : choices) {
                    JsonObject choiceJson = element.getAsJsonObject();

                    Choice.Type type = choiceJson.has("type") ? Choice.Type.valueOf(
                            choiceJson.get("type").getAsString()
                    ) : Choice.Type.CONTINUE;

                    String text = choiceJson.get("text").getAsString();
                    String next = choiceJson.has("next")
                            ? choiceJson.get("next").getAsString()
                            : null;

                    String parameter = null;
                    switch (type) {
                        case QUEST_BEGIN, QUEST_END ->
                                parameter = choiceJson.get("quest").getAsString();
                        case TRANSFER_DIALOGUE ->
                                parameter = choiceJson.get("dialogue").getAsString();
                    }

                    choicesList.add(
                            new Choice(type, text, next, parameter)
                    );
                }
            }

            voiceLineList.add(
                    new VoiceLine(
                            entry.getKey(),
                            lines,
                            choicesList.toArray(new Choice[0])
                    )
            );
        }

        return voiceLineList;
    }
}
