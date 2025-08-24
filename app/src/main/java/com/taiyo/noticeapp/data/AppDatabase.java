package com.taiyo.noticeapp.data;


import android.content.Context;


import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;


@Database(entities = {GroupEntity.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract GroupDao groupDao();


    private static volatile AppDatabase INSTANCE;


    public static AppDatabase get(Context ctx) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(ctx.getApplicationContext(), AppDatabase.class, "notice.db").build();
                }
            }
        }
        return INSTANCE;
    }
}