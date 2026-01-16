package org.example.files;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.example.Main;
import org.example.npc.Interaction.NpcDialogue;
import org.example.npc.Interaction.dialogue.Dialogue;
import org.example.npc.Npc;
import org.example.util.FileUtils;

import java.io.File;
import java.io.FileReader;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class NpcFile {

    public static Npc[] getAllNpc(String path) {
        List<Npc> npcList = new ArrayList<>();

        if (path == null) {
            path = FileUtils.NPC_DIRECTORY_PATH;
        }

        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File[] files = dir.listFiles();
        if (files == null || files.length == 0) {
            return new Npc[0];
        }

        for (File file : files) {
            if (file.isDirectory()) {
                npcList.addAll(
                        Arrays.asList(getAllNpc(file.getAbsolutePath()))
                );
                continue;
            }

            if (!file.isFile()) {
                continue;
            }

            try (FileReader reader = new FileReader(file)) {
                JsonObject jsonObject = JsonParser
                        .parseReader(reader)
                        .getAsJsonObject();

                Npc npc = new Npc(
                        jsonObject.get("name").getAsString(),
                        jsonObject.get("id").getAsString(),
                        getNpcDialogue(jsonObject.getAsJsonObject("dialogues"))
                );

                npcList.add(npc);

            } catch (Exception e) {
                Main.LOGGER.atSevere().log("Failed to load NPC file: " + file.getAbsolutePath());
                e.printStackTrace();
            }
        }

        if(path.isEmpty()) Main.LOGGER.atInfo().log("Loaded " + npcList.toArray().length + " Npc Files");
        return npcList.toArray(new Npc[0]);
    }

    static NpcDialogue[] getNpcDialogue(JsonObject dialogueObject) {
        List<NpcDialogue> npcDialogueList = new ArrayList<>();

        if (dialogueObject == null) {
            return new NpcDialogue[0];
        }

        for (Map.Entry<String, JsonElement> entry : dialogueObject.entrySet()) {
            JsonObject obj = entry.getValue().getAsJsonObject();

            if (!obj.has("name")) {
                continue;
            }

            npcDialogueList.add(
                    new NpcDialogue(obj.get("name").getAsString())
            );
        }

        return npcDialogueList.toArray(new NpcDialogue[0]);
    }
}
