package com.udh.zaikoling.model;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
@Dao
public interface ResultadoListeningDAO {

    @Insert
    long insertar(ResultadoListeningEntity resultado);
    @Query("SELECT * FROM resultados_listening ORDER BY fecha DESC")
    List<ResultadoListeningEntity> listar();
    @Query("SELECT COUNT(*) FROM resultados_listening")
    int contarEjercicios();
    @Query("SELECT COUNT(*) FROM resultados_listening WHERE correcto = 1")
    int contarCorrectos();
    @Query("SELECT COUNT(*) FROM resultados_listening WHERE correcto = 0")
    int contarIncorrectos();
    @Query("SELECT COUNT(*) FROM resultados_listening WHERE fecha >= :fechaInicio AND fecha < :fechaFin")
    int contarEjerciciosPeriodo(long fechaInicio, long fechaFin);
    @Query("SELECT COUNT(*) FROM resultados_listening WHERE correcto = 1 AND fecha >= :fechaInicio AND fecha < :fechaFin")
    int contarCorrectosPeriodo(long fechaInicio, long fechaFin);
    @Query("SELECT COUNT(*) FROM resultados_listening WHERE correcto = 0 AND fecha >= :fechaInicio AND fecha < :fechaFin")
    int contarIncorrectosPeriodo(long fechaInicio, long fechaFin);}
