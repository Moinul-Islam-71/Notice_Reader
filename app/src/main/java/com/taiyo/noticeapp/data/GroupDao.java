package com.taiyo.noticeapp.data;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;


import java.util.List;


@Dao
public interface GroupDao {
    @Query("SELECT * FROM selected_groups")
    List<GroupEntity> getAll();


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void upsert(GroupEntity entity);


    @Delete
    void delete(GroupEntity entity);


    @Query("DELETE FROM selected_groups")
    void clear();
}