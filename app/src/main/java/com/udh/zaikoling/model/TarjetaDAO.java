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
    long insertar(TarjetaEntity tarjeta);
    @Update
    int actualizar(TarjetaEntity tarjeta);
    @Delete
    int eliminar(TarjetaEntity tarjeta);
    @Query("SELECT * FROM tarjetas ORDER BY palabra")
    List<TarjetaEntity> listar();
    @Query("SELECT * FROM tarjetas WHERE id = :id")
    TarjetaEntity buscarPorId(int id);
    @Query("SELECT * FROM tarjetas WHERE nivel = :nivel ORDER BY palabra")
    List<TarjetaEntity> listarPorNivel(String nivel);
    @Query("SELECT * FROM tarjetas WHERE fechaProximoRepaso = 0 OR fechaProximoRepaso <= :fechaActual ORDER BY palabra")
    List<TarjetaEntity> listarTarjetasParaRepasar(long fechaActual);
    @Query("SELECT * FROM tarjetas WHERE (fechaProximoRepaso = 0 OR fechaProximoRepaso <= :fechaActual) AND nivel = :nivel ORDER BY palabra")
    List<TarjetaEntity> listarTarjetasParaRepasarPorNivel(
            long fechaActual,
            String nivel);}
