package org.example.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Parser {
    public static Object parseItem(JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return null;
        }

        if (element.isJsonPrimitive()) {
            JsonPrimitive primitive = element.getAsJsonPrimitive();

            if (primitive.isBoolean()) {
                return primitive.getAsBoolean();
            }
            if (primitive.isNumber()) {
                return convertNumber(primitive);
            }
            if (primitive.isString()) {
                return primitive.getAsString();
            }
        }

        if (element.isJsonObject()) {
            JsonObject object = element.getAsJsonObject();
            Map<String, Object> map = new HashMap<>();

            for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
                map.put(entry.getKey(), parseItem(entry.getValue()));
            }

            return map;
        }

        if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            List<Object> list = new ArrayList<>();

            for (JsonElement item : array) {
                list.add(parseItem(item));
            }

            return list;
        }

        throw new IllegalArgumentException("Unsupported JsonElement: " + element);
    }

    public static Object convertNumber(JsonPrimitive primitive) {
        if (!primitive.isNumber()) {
            throw new IllegalArgumentException("Expected number, got: " + primitive);
        }

        String raw = primitive.getAsString();

        if (raw.contains("e") || raw.contains("E")) {
            throw new IllegalArgumentException("Scientific notation is not allowed: " + raw);
        }

        if (raw.contains(".")) {
            try {
                return Float.parseFloat(raw);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid float value: " + raw);
            }
        }

        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid integer value or out of range: " + raw);
        }
    }

}
