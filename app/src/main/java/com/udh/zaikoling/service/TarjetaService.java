package com.udh.zaikoling.service;
import com.udh.zaikoling.model.TarjetaEntity;
import java.util.List;
public class TarjetaService {
    public String validarTarjeta(
            String palabra,
            String traduccion,
            String nivel) {
        if (palabra == null || palabra.trim().isEmpty()) {
            return "Debes ingresar una palabra.";}
        if (traduccion == null || traduccion.trim().isEmpty()) {
            return "Debes ingresar la traducción.";}
        if (nivel == null || nivel.trim().isEmpty()) {
            return "Debes seleccionar un nivel.";}
        if (!nivel.equals("Principiante")
                && !nivel.equals("Intermedio")
                && !nivel.equals("Avanzado")) {
            return "El nivel seleccionado no es válido.";}
        return null;}
    public boolean existeDuplicado(
            String palabra,
            String nivel,
            List<TarjetaEntity> tarjetas,
            int idExcluir) {
        for (TarjetaEntity tarjeta : tarjetas) {
            if (tarjeta.id != idExcluir
                    && tarjeta.palabra != null
                    && tarjeta.nivel != null
                    && tarjeta.palabra.trim().equalsIgnoreCase(palabra.trim())
                    && tarjeta.nivel.equalsIgnoreCase(nivel)) {
                return true;}}
        return false;}
    public void registrarRepaso(
            TarjetaEntity tarjeta,
            boolean respuestaCorrecta) {
        long fechaActual = System.currentTimeMillis();
        tarjeta.fechaUltimoRepaso = fechaActual;
        if (respuestaCorrecta) {
            if (tarjeta.intervaloDias == 0) {
                tarjeta.intervaloDias = 1;
            } else if (tarjeta.intervaloDias == 1) {
                tarjeta.intervaloDias = 3;
            } else if (tarjeta.intervaloDias == 3) {
                tarjeta.intervaloDias = 7;} else {
                tarjeta.intervaloDias = 15;}
        } else {
            tarjeta.intervaloDias = 1;}
        tarjeta.fechaProximoRepaso = fechaActual
                + (tarjeta.intervaloDias * 24L * 60L * 60L * 1000L);}}
