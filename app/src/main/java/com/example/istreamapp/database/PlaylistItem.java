package com.example.istreamapp.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class PlaylistItem {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String videoUrl;
    public int userId;
}