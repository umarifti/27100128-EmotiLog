package com.example.a27100128_emotilog;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class EmotionLog {

    private static final String PREFS_NAME = "emotilog_prefs";
    private static final String KEY_ENTRIES = "entries";

    private static EmotionLog instance;
    private final List<EmotionEntry> entries;
    private final SharedPreferences prefs;

    private EmotionLog(Context context) {
        entries = new ArrayList<>();
        prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        loadEntries();
    }


    // needs app context so we can access shared prefs
    public static synchronized EmotionLog getInstance(Context context) {
        if (instance == null) {
            instance = new EmotionLog(context);
        }
        return instance;
    }


    public void addEntry(String emoticon, String label) {
        entries.add(new EmotionEntry(emoticon, label));
        saveEntries();
    }


    public List<EmotionEntry> getEntries() {
        return Collections.unmodifiableList(entries);
    }


    public int getTotalCount() {
        return entries.size();
    }


    public Map<String, int[]> getSummary() {
        // int[] stores {count}, using array to allow map value updates
        // key format: "emoticon label"
        Map<String, int[]> summary = new LinkedHashMap<>();
        for (EmotionEntry entry : entries) {
            String key = entry.getEmoticon() + " " + entry.getLabel();
            if (summary.containsKey(key)) {
                summary.get(key)[0]++;
            } else {
                summary.put(key, new int[]{1});
            }
        }
        return summary;
    }

    // save all entries as json to shared prefs
    private void saveEntries() {
        JSONArray jsonArray = new JSONArray();
        for (EmotionEntry entry : entries) {
            try {
                JSONObject obj = new JSONObject();
                obj.put("emoticon", entry.getEmoticon());
                obj.put("label", entry.getLabel());
                obj.put("timestamp", entry.getTimestamp());
                jsonArray.put(obj);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        prefs.edit().putString(KEY_ENTRIES, jsonArray.toString()).apply();
    }

    // load entries back from shared prefs on startup
    private void loadEntries() {
        String json = prefs.getString(KEY_ENTRIES, null);
        if (json == null) return;

        try {
            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                String emoticon = obj.getString("emoticon");
                String label = obj.getString("label");
                long timestamp = obj.getLong("timestamp");
                entries.add(new EmotionEntry(emoticon, label, timestamp));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
