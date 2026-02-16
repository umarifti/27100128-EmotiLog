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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_summary);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EmotionLog emotionLog = EmotionLog.getInstance(this);
        Map<String, int[]> summary = emotionLog.getSummary();

        TextView tvTotalCount = findViewById(R.id.tv_total_count);
        TextView tvNoSummary = findViewById(R.id.tv_no_summary);
        RecyclerView rvSummary = findViewById(R.id.rv_summary);

        tvTotalCount.setText("Total: " + emotionLog.getTotalCount() + " events");

        if (summary.isEmpty()) {
            tvNoSummary.setVisibility(View.VISIBLE);
            rvSummary.setVisibility(View.GONE);
        } else {
            tvNoSummary.setVisibility(View.GONE);
            rvSummary.setVisibility(View.VISIBLE);
            List<Map.Entry<String, int[]>> summaryList = new ArrayList<>(summary.entrySet());
            rvSummary.setLayoutManager(new LinearLayoutManager(this));
            rvSummary.setAdapter(new SummaryAdapter(summaryList));
        }
    }
}
