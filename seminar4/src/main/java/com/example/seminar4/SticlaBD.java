package com.example.seminar4;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity(tableName = "Sticla")
public class SticlaBD implements Serializable
{
    @PrimaryKey(autoGenerate = true)
    int id;

    @ColumnInfo(name="brand")
    String brand;

    @ColumnInfo(name="tipApa")
    String tip_apa;

    int volum;
    float pret;
    float nota;

    public SticlaBD(int id, String brand, String tip_apa, int volum, float pret, float nota) {
        this.id = id;
        this.brand = brand;
        this.tip_apa = tip_apa;
        this.volum = volum;
        this.pret = pret;
        this.nota = nota;
    }

    @Override
    public String toString() {
        return  "id=" + id +
                ", '" + brand + '\'' +
                ", " + tip_apa + '\'' +
                ", volum=" + volum + " ml" +
                ", pret=" + pret + " RON" +
                ", nota=" + nota +" stele";
    }
}
