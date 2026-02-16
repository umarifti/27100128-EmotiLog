package com.example.a27100128_emotilog;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {

    private EmotionLog emotionLog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        emotionLog = EmotionLog.getInstance(this);
        setupEmoticonButtons();
        setupNavigationButtons();
    }


    private void setupEmoticonButtons() {
        setupSingleButton(R.id.btn_happy, R.string.emoji_happy, R.string.label_happy);
        setupSingleButton(R.id.btn_sad, R.string.emoji_sad, R.string.label_sad);
        setupSingleButton(R.id.btn_angry, R.string.emoji_angry, R.string.label_angry);
        setupSingleButton(R.id.btn_scared, R.string.emoji_scared, R.string.label_scared);
        setupSingleButton(R.id.btn_tired, R.string.emoji_tired, R.string.label_tired);
        setupSingleButton(R.id.btn_loved, R.string.emoji_loved, R.string.label_loved);
    }


    // wires up a single emoji button to log the emotion on tap
    private void setupSingleButton(int buttonId, int emojiResId, int labelResId) {
        Button button = findViewById(buttonId);
        String emoji = getString(emojiResId);
        String label = getString(labelResId);
        button.setOnClickListener(v -> {
            emotionLog.addEntry(emoji, label);
            Toast.makeText(this, label + " logged", Toast.LENGTH_SHORT).show();
        });
    }


    private void setupNavigationButtons() {
        findViewById(R.id.btn_view_events).setOnClickListener(v -> {
            startActivity(new Intent(this, EventsListActivity.class));
        });

        findViewById(R.id.btn_view_summary).setOnClickListener(v -> {
            startActivity(new Intent(this, SummaryActivity.class));
        });
    }
}
