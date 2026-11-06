package com.udh.zaikoling.model;
public class Tarjeta {
    private String palabra;
    private String traduccion;
    private String ejemplo;
    public Tarjeta(String palabra, String traduccion, String ejemplo) {
        this.palabra = palabra;
        this.traduccion = traduccion;
        this.ejemplo = ejemplo;
    }
    public String getPalabra() {
        return palabra;
    }
    public String getTraduccion() {
        return traduccion;
    }
    public String getEjemplo() {
        return ejemplo;
    }}
