package com.example.netbroadcastreceiver;

import androidx.room.Dao;
import androidx.room.Insert;

@Dao
public interface NetworkStatusDao {

    @Insert
    void insert(NetworkStatusEntity entity);
}
