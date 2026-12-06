package com.example.seminar4;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {SticlaBD.class}, version=1)
public abstract class SticlaDatabase extends RoomDatabase {
    public abstract SticlaDAO getSticlaDao();
}
