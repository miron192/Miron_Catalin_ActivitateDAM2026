package com.example.sem4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;


@Dao
public interface MancareDao {
    @Insert
    void insert(Mancare mancare);

    @Query("SELECT * FROM Mancare")
    List<Mancare> getAll();

    @Query("SELECT * FROM Mancare WHERE Denumire = :denumire")
    Mancare getByDenumire(String denumire);


    @Delete
    int delete(Mancare mancare);
}
