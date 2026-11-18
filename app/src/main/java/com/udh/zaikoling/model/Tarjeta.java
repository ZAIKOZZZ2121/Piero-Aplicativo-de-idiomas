package com.udh.zaikoling.model;
public class Tarjeta {
    private String palabra;
    private String traduccion;
    private String ejemplo;
    private String nivel;
    public Tarjeta(String palabra, String traduccion, String ejemplo, String nivel) {
        this.palabra = palabra;
        this.traduccion = traduccion;
        this.ejemplo = ejemplo;
        this.nivel = nivel;
    }
    public String getPalabra() {
        return palabra;
    }
    public String getTraduccion() {
        return traduccion;
    }
    public String getEjemplo() {
        return ejemplo;
    }
    public String getNivel() {
        return nivel;}}