package com.udh.zaikoling.model;
import java.util.ArrayList;
import java.util.List;
public class ListaTarjetas {
    public static List<Tarjeta> obtenerTarjetas() {
        List<Tarjeta> tarjetas = new ArrayList<>();
        tarjetas.add(new Tarjeta(
                "Hello",
                "Hola",
                "Hello, how are you?",
                "Principiante"));
        tarjetas.add(new Tarjeta(
                "Beautiful",
                "Hermoso",
                "What a beautiful day!",
                "Intermedio"));
        tarjetas.add(new Tarjeta(
                "Nevertheless",
                "Sin embargo",
                "Nevertheless, we must continue.",
                "Avanzado"));
        return tarjetas;}}
