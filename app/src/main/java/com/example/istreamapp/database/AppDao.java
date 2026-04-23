package com.example.istreamapp.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface AppDao {

    @Insert
    void insertUser(User user);

    @Query("SELECT * FROM User WHERE username = :username AND password = :password LIMIT 1")
    User login(String username, String password);

    @Query("SELECT * FROM User WHERE username = :username LIMIT 1")
    User getUserByUsername(String username);

    @Insert
    void insertPlaylistItem(PlaylistItem item);

    @Query("SELECT * FROM PlaylistItem WHERE userId = :userId")
    List<PlaylistItem> getPlaylistByUserId(int userId);
}