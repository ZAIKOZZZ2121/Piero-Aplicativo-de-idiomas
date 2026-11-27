package com.udh.zaikoling.model;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
@Dao
public interface RepasoTarjetaDAO {
    @Insert
    long insertar(RepasoTarjetaEntity repaso);
    @Query("SELECT * FROM repasos_tarjetas ORDER BY fecha DESC")
    List<RepasoTarjetaEntity> listar();
    @Query("SELECT COUNT(*) FROM repasos_tarjetas")
    int contarRepasos();
    @Query("SELECT COUNT(*) FROM repasos_tarjetas WHERE recordo = 1")
    int contarRecordados();
    @Query("SELECT COUNT(*) FROM repasos_tarjetas WHERE recordo = 0")
    int contarNoRecordados();
    @Query("SELECT COUNT(*) FROM repasos_tarjetas WHERE fecha >= :fechaInicio AND fecha < :fechaFin")
    int contarRepasosPeriodo(long fechaInicio, long fechaFin);
    @Query("SELECT COUNT(*) FROM repasos_tarjetas WHERE recordo = 1 AND fecha >= :fechaInicio AND fecha < :fechaFin")
    int contarRecordadosPeriodo(long fechaInicio, long fechaFin);
    @Query("SELECT COUNT(*) FROM repasos_tarjetas WHERE recordo = 0 AND fecha >= :fechaInicio AND fecha < :fechaFin")
    int contarNoRecordadosPeriodo(long fechaInicio, long fechaFin);}
