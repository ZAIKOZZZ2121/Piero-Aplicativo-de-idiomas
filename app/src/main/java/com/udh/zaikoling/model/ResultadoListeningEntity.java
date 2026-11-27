package com.udh.zaikoling.model;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity(tableName = "resultados_listening")
public class ResultadoListeningEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String palabra;
    public String respuesta;
    public boolean correcto;

    public String nivel;
    public long fecha;}
