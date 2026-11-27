package com.udh.zaikoling.service;
import com.udh.zaikoling.model.ResultadoListeningEntity;
public class ListeningService {
    public boolean evaluarRespuesta(String respuesta) {
        if (respuesta == null || respuesta.trim().isEmpty()) {
            return false;}
        return respuesta.trim().equalsIgnoreCase("Hello");}
    public ResultadoListeningEntity crearResultado(
            String palabra,
            String respuesta,
            String nivel) {
        ResultadoListeningEntity resultado =
                new ResultadoListeningEntity();
        resultado.palabra = palabra;
        resultado.respuesta = respuesta;
        resultado.correcto = evaluarRespuesta(respuesta);
        resultado.nivel = nivel;
        resultado.fecha = System.currentTimeMillis();
        return resultado;}}