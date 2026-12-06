package com.example.seminar4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface SticlaDAO {
    @Insert
    void insertSticla(SticlaBD sticla);

    @Query("SELECT * FROM Sticla")
    List<SticlaBD> getAllSticle();

    @Query("SELECT * FROM Sticla WHERE brand=:brandCautat")
    List<SticlaBD> getSticleByBrand(String brandCautat);

    @Update
    void update(SticlaBD sticla);

    @Delete
    void delete(SticlaBD sticla);

    @Query("DELETE FROM Sticla")
    void deleteAll();
}
