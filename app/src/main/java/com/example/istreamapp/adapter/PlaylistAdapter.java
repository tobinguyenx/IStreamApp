package com.example.istreamapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.istreamapp.R;
import com.example.istreamapp.database.PlaylistItem;

import java.util.List;

public class PlaylistAdapter extends RecyclerView.Adapter<PlaylistAdapter.PlaylistViewHolder> {

    public interface OnPlaylistClickListener {
        void onPlaylistClick(PlaylistItem item);
    }

    private List<PlaylistItem> playlist;
    private OnPlaylistClickListener listener;

    public PlaylistAdapter(List<PlaylistItem> playlist, OnPlaylistClickListener listener) {
        this.playlist = playlist;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PlaylistViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_playlist, parent, false);
        return new PlaylistViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaylistViewHolder holder, int position) {
        PlaylistItem item = playlist.get(position);
        holder.textVideoUrl.setText(item.videoUrl);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onPlaylistClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return playlist == null ? 0 : playlist.size();
    }

    static class PlaylistViewHolder extends RecyclerView.ViewHolder {
        TextView textVideoUrl;

        public PlaylistViewHolder(@NonNull View itemView) {
            super(itemView);
            textVideoUrl = itemView.findViewById(R.id.textVideoUrl);
        }
    }
}