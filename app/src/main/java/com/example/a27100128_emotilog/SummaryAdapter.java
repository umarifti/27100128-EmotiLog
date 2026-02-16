package com.example.a27100128_emotilog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Map;

public class SummaryAdapter extends RecyclerView.Adapter<SummaryAdapter.SummaryViewHolder> {

    private final List<Map.Entry<String, int[]>> summaryEntries;

    public SummaryAdapter(List<Map.Entry<String, int[]>> summaryEntries) {
        this.summaryEntries = summaryEntries;
    }

    @NonNull
    @Override
    public SummaryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_summary, parent, false);
        return new SummaryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SummaryViewHolder holder, int position) {
        Map.Entry<String, int[]> entry = summaryEntries.get(position);
        // Key format is "emoticon label", split to get parts
        String key = entry.getKey();
        int spaceIndex = key.indexOf(' ');
        String emoticon = key.substring(0, spaceIndex);
        String label = key.substring(spaceIndex + 1);
        int count = entry.getValue()[0];

        holder.tvEmoticon.setText(emoticon);
        holder.tvLabel.setText(label);
        holder.tvCount.setText(String.valueOf(count));
    }

    @Override
    public int getItemCount() {
        return summaryEntries.size();
    }

    static class SummaryViewHolder extends RecyclerView.ViewHolder {
        final TextView tvEmoticon;
        final TextView tvLabel;
        final TextView tvCount;

        SummaryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEmoticon = itemView.findViewById(R.id.tv_summary_emoticon);
            tvLabel = itemView.findViewById(R.id.tv_summary_label);
            tvCount = itemView.findViewById(R.id.tv_summary_count);
        }
    }
}
