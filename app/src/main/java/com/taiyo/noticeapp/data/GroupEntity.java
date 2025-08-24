package com.taiyo.noticeapp.data;


import androidx.room.Entity;
import androidx.room.PrimaryKey;


@Entity(tableName = "selected_groups")
public class GroupEntity {
    @PrimaryKey @androidx.annotation.NonNull
    public String id;
    public String name;


    public GroupEntity(String id, String name) {
        this.id = id;
        this.name = name;
    }
}