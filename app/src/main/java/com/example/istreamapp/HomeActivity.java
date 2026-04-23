package com.example.istreamapp;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.istreamapp.database.AppDatabase;
import com.example.istreamapp.database.PlaylistItem;

public class HomeActivity extends AppCompatActivity {
    private EditText editVideoUrl;
    private Button btnPlay, btnAddToPlaylist, btnMyPlaylist, btnLogout;
    private WebView webViewPlayer;
    private AppDatabase db;
    private int userId;
    private String currentVideoUrl = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        db = AppDatabase.getInstance(this);

        editVideoUrl = findViewById(R.id.editVideoUrl);
        btnPlay = findViewById(R.id.btnPlay);
        btnAddToPlaylist = findViewById(R.id.btnAddToPlaylist);
        btnMyPlaylist = findViewById(R.id.btnMyPlaylist);
        btnLogout = findViewById(R.id.btnLogout);
        webViewPlayer = findViewById(R.id.webViewPlayer);

        userId = getIntent().getIntExtra("userId", -1);

        String videoFromPlaylist = getIntent().getStringExtra("videoUrl");
        if (videoFromPlaylist != null) {
            editVideoUrl.setText(videoFromPlaylist);
        }

        WebSettings webSettings = webViewPlayer.getSettings();
        webSettings.setJavaScriptEnabled(true);

        btnPlay.setOnClickListener(v -> {
            String url = editVideoUrl.getText().toString().trim();

            if (!isValidYouTubeUrl(url)) {
                Toast.makeText(this, "Invalid YouTube URL", Toast.LENGTH_SHORT).show();
                return;
            }

            currentVideoUrl = url;
            String embedUrl = convertToEmbedUrl(url);
            loadVideo(embedUrl);
        });

        btnAddToPlaylist.setOnClickListener(v -> {
            if (currentVideoUrl.isEmpty()) {
                Toast.makeText(this, "Play a valid video first", Toast.LENGTH_SHORT).show();
                return;
            }

            PlaylistItem item = new PlaylistItem();
            item.videoUrl = currentVideoUrl;
            item.userId = userId;
            db.appDao().insertPlaylistItem(item);

            Toast.makeText(this, "Added to playlist", Toast.LENGTH_SHORT).show();
        });

        btnMyPlaylist.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, PlaylistActivity.class);
            intent.putExtra("userId", userId);
            startActivity(intent);
        });

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private boolean isValidYouTubeUrl(String url) {
        return url.contains("youtube.com/watch?v=") || url.contains("youtu.be/");
    }

    private String convertToEmbedUrl(String url) {
        String videoId = "";

        if (url.contains("youtube.com/watch?v=")) {
            int index = url.indexOf("v=");
            videoId = url.substring(index + 2);
            int ampIndex = videoId.indexOf("&");
            if (ampIndex != -1) {
                videoId = videoId.substring(0, ampIndex);
            }
        } else if (url.contains("youtu.be/")) {
            int index = url.lastIndexOf("/");
            videoId = url.substring(index + 1);
        }

        return "https://www.youtube.com/embed/" + videoId;
    }

    private void loadVideo(String embedUrl) {
        String html = "<html><body style='margin:0;padding:0;'>" +
                "<iframe width='100%' height='100%' src='" + embedUrl + "' " +
                "frameborder='0' allowfullscreen></iframe>" +
                "</body></html>";

        webViewPlayer.loadData(html, "text/html", "utf-8");
    }
}