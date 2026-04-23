package com.example.istreamapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.istreamapp.adapter.PlaylistAdapter;
import com.example.istreamapp.database.AppDatabase;
import com.example.istreamapp.database.PlaylistItem;

import java.util.List;

public class PlaylistActivity extends AppCompatActivity {

    private RecyclerView recyclerPlaylist;
    private Button btnLogoutPlaylist;
    private AppDatabase db;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_playlist);

        db = AppDatabase.getInstance(this);
        userId = getIntent().getIntExtra("userId", -1);

        recyclerPlaylist = findViewById(R.id.recyclerPlaylist);
        btnLogoutPlaylist = findViewById(R.id.btnLogoutPlaylist);

        List<PlaylistItem> playlist = db.appDao().getPlaylistByUserId(userId);

        recyclerPlaylist.setLayoutManager(new LinearLayoutManager(this));
        recyclerPlaylist.setAdapter(new PlaylistAdapter(playlist, item -> {
            Intent intent = new Intent(PlaylistActivity.this, HomeActivity.class);
            intent.putExtra("userId", userId);
            intent.putExtra("videoUrl", item.videoUrl);
            startActivity(intent);
        }));

        btnLogoutPlaylist.setOnClickListener(v -> {
            Intent intent = new Intent(PlaylistActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}