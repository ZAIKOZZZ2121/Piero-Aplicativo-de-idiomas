package com.udh.zaikoling.model;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity(tableName = "repasos_tarjetas")
public class RepasoTarjetaEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public int idTarjeta;
    public String palabra;
    public boolean recordo;
    public long fecha;}
