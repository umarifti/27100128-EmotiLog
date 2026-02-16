package com.example.a27100128_emotilog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;


public class EventsListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_events_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EmotionLog emotionLog = EmotionLog.getInstance(this);
        List<EmotionEntry> entries = emotionLog.getEntries();

        TextView tvEventCount = findViewById(R.id.tv_event_count);
        TextView tvNoEvents = findViewById(R.id.tv_no_events);
        RecyclerView rvEvents = findViewById(R.id.rv_events);

        tvEventCount.setText("Total: " + entries.size() + " events");

        if (entries.isEmpty()) {
            tvNoEvents.setVisibility(View.VISIBLE);
            rvEvents.setVisibility(View.GONE);
        } else {
            tvNoEvents.setVisibility(View.GONE);
            rvEvents.setVisibility(View.VISIBLE);
            rvEvents.setLayoutManager(new LinearLayoutManager(this));
            rvEvents.setAdapter(new EventsAdapter(entries));
        }
    }
}
