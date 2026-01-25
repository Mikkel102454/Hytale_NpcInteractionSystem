package org.example.files;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import org.example.npc.Interaction.dialogue.Dialogue;
import org.example.util.FileUtils;

import java.io.*;

public class SaveFile {
    public static void saveQuestFile(JsonArray jsonArray){
        String path = FileUtils.DATA_DIRECTORY_PATH;

        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try {
            try (Writer writer = new FileWriter(dir.toPath().resolve("quest.json").toFile())) {
                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                gson.toJson(jsonArray, writer);
            }
        } catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public static JsonArray readQuestFile() {
        String path = FileUtils.DATA_DIRECTORY_PATH;

        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try (Reader reader = new FileReader(dir.toPath().resolve("quest.json").toFile())) {
            Gson gson = new GsonBuilder().create();
            JsonElement element = gson.fromJson(reader, JsonElement.class);

            if (element == null || !element.isJsonArray()) {
                return new JsonArray();
            }

            return element.getAsJsonArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to read quest file", e);
        }
    }

    public static void saveNpcFile(JsonArray jsonArray){
        String path = FileUtils.DATA_DIRECTORY_PATH;

        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try {
            try (Writer writer = new FileWriter(dir.toPath().resolve("npc.json").toFile())) {
                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                gson.toJson(jsonArray, writer);
            }
        } catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public static JsonArray readNpcFile() {
        String path = FileUtils.DATA_DIRECTORY_PATH;

        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try (Reader reader = new FileReader(dir.toPath().resolve("npc.json").toFile())) {
            Gson gson = new GsonBuilder().create();
            JsonElement element = gson.fromJson(reader, JsonElement.class);

            if (element == null || !element.isJsonArray()) {
                return new JsonArray();
            }

            return element.getAsJsonArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to read npc file", e);
        }
    }
}
