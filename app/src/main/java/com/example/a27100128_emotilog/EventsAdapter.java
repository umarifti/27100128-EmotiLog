package com.example.a27100128_emotilog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;


public class EventsAdapter extends RecyclerView.Adapter<EventsAdapter.EventViewHolder> {

    private final List<EmotionEntry> entries;

    public EventsAdapter(List<EmotionEntry> entries) {
        this.entries = entries;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_event, parent, false);
        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        EmotionEntry entry = entries.get(position);
        holder.tvEmoticon.setText(entry.getEmoticon());
        holder.tvLabel.setText(entry.getLabel());
        holder.tvTimestamp.setText(entry.getFormattedTimestamp());
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    static class EventViewHolder extends RecyclerView.ViewHolder {
        final TextView tvEmoticon;
        final TextView tvLabel;
        final TextView tvTimestamp;

        EventViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEmoticon = itemView.findViewById(R.id.tv_event_emoticon);
            tvLabel = itemView.findViewById(R.id.tv_event_label);
            tvTimestamp = itemView.findViewById(R.id.tv_event_timestamp);
        }
    }
}
