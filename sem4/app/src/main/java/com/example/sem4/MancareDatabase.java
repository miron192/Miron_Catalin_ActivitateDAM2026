package com.example.sem4;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;


@Database(entities = {Mancare.class}, version = 1)
public abstract class MancareDatabase extends RoomDatabase {

    public abstract MancareDao mancareDao();

    private static MancareDatabase instance;

    public static MancareDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context, MancareDatabase.class, "mancare_db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
    }
}