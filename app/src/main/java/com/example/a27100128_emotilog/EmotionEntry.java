package com.example.a27100128_emotilog;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


public class EmotionEntry {

    private final String emoticon;
    private final String label;
    private final long timestamp;


    public EmotionEntry(String emoticon, String label) {
        this.emoticon = emoticon;
        this.label = label;
        this.timestamp = System.currentTimeMillis();
    }

    // used when restoring saved entries from storage
    public EmotionEntry(String emoticon, String label, long timestamp) {
        this.emoticon = emoticon;
        this.label = label;
        this.timestamp = timestamp;
    }

    public String getEmoticon() {
        return emoticon;
    }

    public String getLabel() {
        return label;
    }

    public long getTimestamp() {
        return timestamp;
    }


    public String getFormattedTimestamp() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date(timestamp));
    }
}
