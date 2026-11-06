package com.udh.zaikoling.model;
import java.util.ArrayList;
import java.util.List;
public class ListaTarjetas {
    public static List<Tarjeta> obtenerTarjetas() {
        List<Tarjeta> tarjetas = new ArrayList<>();
        tarjetas.add(new Tarjeta("Hello", "Hola", "Hello, how are you?"));
        tarjetas.add(new Tarjeta("Book", "Libro", "I read a book."));
        tarjetas.add(new Tarjeta("House", "Casa", "This is my house."));
        tarjetas.add(new Tarjeta("Water", "Agua", "I drink water."));
        tarjetas.add(new Tarjeta("Friend", "Amigo", "He is my friend."));
        return tarjetas;}}
