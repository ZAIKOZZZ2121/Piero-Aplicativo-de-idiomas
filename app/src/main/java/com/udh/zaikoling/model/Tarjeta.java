package com.udh.zaikoling.model;
public class Tarjeta {
    private int id;
    private String palabra;
    private String traduccion;
    private String ejemplo;
    private String nivel;
    private long fechaProximoRepaso;
    public Tarjeta(String palabra, String traduccion, String ejemplo, String nivel) {
        this.palabra = palabra;
        this.traduccion = traduccion;
        this.ejemplo = ejemplo;
        this.nivel = nivel;}
    public Tarjeta(int id, String palabra, String traduccion, String ejemplo, String nivel) {
        this.id = id;
        this.palabra = palabra;
        this.traduccion = traduccion;
        this.ejemplo = ejemplo;
        this.nivel = nivel;}
    public Tarjeta(int id, String palabra, String traduccion,
                   String ejemplo, String nivel, long fechaProximoRepaso) {
        this.id = id;
        this.palabra = palabra;
        this.traduccion = traduccion;
        this.ejemplo = ejemplo;
        this.nivel = nivel;
        this.fechaProximoRepaso = fechaProximoRepaso;}
    public int getId() {
        return id;}
    public String getPalabra() {
        return palabra;}
    public String getTraduccion() {
        return traduccion;}
    public String getEjemplo() {
        return ejemplo;}
    public String getNivel() {
        return nivel;}
    public long getFechaProximoRepaso() {
        return fechaProximoRepaso;}}
