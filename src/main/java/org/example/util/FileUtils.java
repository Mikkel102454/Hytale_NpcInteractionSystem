package org.example.util;

import com.hypixel.hytale.server.core.Constants;
import org.example.Main;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Path;

public class FileUtils {
    public static String MAIN_PATH;
    public static String NPC_DIRECTORY_PATH;
    public static String DIALOGUE_DIRECTORY_PATH;
    public static String QUEST_DIRECTORY_PATH;
    public static String DATA_DIRECTORY_PATH;

    public static void ensureDirectory(String path) {
        File file = new File(path);
        if (!file.exists()) {
            file.mkdirs();
        }

    }

    public static void ensureMainDirectory() {
        ensureDirectory(MAIN_PATH);
    }

    public static File ensureFile(String path, String defaultContent) {
        ensureDirectory(path);
        File file = new File(path);
        if (!file.exists()) {
            try {
                file.createNewFile();
                FileWriter writer = new FileWriter(file);
                writer.write(defaultContent);
                writer.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return file;
    }

    static {
        Path path = Constants.UNIVERSE_PATH.resolve("../mods/Npc_Interaction_System").toAbsolutePath();
        MAIN_PATH = path.toString();
        NPC_DIRECTORY_PATH = path.resolve("Npc").toString();
        DIALOGUE_DIRECTORY_PATH = path.resolve("Dialogues").toString();
        QUEST_DIRECTORY_PATH = path.resolve("Quests").toString();
        DATA_DIRECTORY_PATH = path.resolve("data").toString();

        Main.LOGGER.atSevere().log(NPC_DIRECTORY_PATH);
    }
}