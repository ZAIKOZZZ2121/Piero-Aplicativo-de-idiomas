package com.udh.zaikoling.model;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
@Dao
public interface TarjetaDAO {
    @Insert
    void insertar(TarjetaEntity tarjeta);
    @Update
    void actualizar(TarjetaEntity tarjeta);
    @Delete
    void eliminar(TarjetaEntity tarjeta);
    @Query("SELECT * FROM tarjetas")
    List<TarjetaEntity> listar();
    @Query("SELECT * FROM tarjetas WHERE id = :id")
    TarjetaEntity buscarPorId(int id);}
