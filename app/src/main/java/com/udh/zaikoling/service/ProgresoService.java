package com.udh.zaikoling.service;
public class ProgresoService {
    public int calcularPorcentajeCorrectas(int correctas, int total) {
        if (total <= 0) {
            return 0;}
        return (correctas * 100) / total;}
    public int calcularPorcentajeIncorrectas(int incorrectas, int total) {

        if (total <= 0) {
            return 0;}
        return (incorrectas * 100) / total;}
    public int calcularPorcentajeSemanal(int ejerciciosSemana, int totalEjercicios) {

        if (totalEjercicios <= 0) {
            return 0;}
        return (ejerciciosSemana * 100) / totalEjercicios;}
    public int calcularPrecisionSemanal(int correctas, int total) {

        if (total <= 0) {
            return 0;
        }
        return (correctas * 100) / total;}}
