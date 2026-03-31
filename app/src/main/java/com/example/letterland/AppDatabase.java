package com.example.letterland;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

// 🚀 Notice version is now 4 to apply the new ID system!
@Database(entities = {WordEntry.class, LogEntry.class}, version = 4, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract WordDao wordDao();
    public abstract LogDao logDao();

    private static AppDatabase instance;

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "letterland_database")
                    .fallbackToDestructiveMigration() // Safely clears old data to apply the new table!
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
    }
}