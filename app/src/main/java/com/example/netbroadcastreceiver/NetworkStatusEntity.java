package com.example.netbroadcastreceiver;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "network_status")
public class NetworkStatusEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "status_title")
    public String statusTitle;

    public NetworkStatusEntity(String statusTitle) {
        this.statusTitle = statusTitle;
    }
}
