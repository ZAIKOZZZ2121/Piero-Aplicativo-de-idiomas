package com.udh.zaikoling.model;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;
import androidx.annotation.NonNull;
@Entity(tableName = "tarjetas")
public class TarjetaEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    @ColumnInfo(name = "palabra")
    public String palabra;
    public String traduccion;
    public String ejemplo;
    @NonNull
    @ColumnInfo(name = "nivel", defaultValue = "'Basico'")
    public String nivel;}
