package com.udh.zaikoling.service;
import com.udh.zaikoling.model.ResultadoListeningEntity;
import java.util.ArrayList;
import java.util.List;
public class ListeningService {
    public static class PreguntaListening {
        public String enunciado;
        public String[] alternativas;
        public int respuestaCorrecta;
        public PreguntaListening(
                String enunciado,
                String[] alternativas,
                int respuestaCorrecta) {
            this.enunciado = enunciado;
            this.alternativas = alternativas;
            this.respuestaCorrecta = respuestaCorrecta;}}
    public List<PreguntaListening> obtenerPreguntas(String nivel) {
        List<PreguntaListening> preguntas = new ArrayList<>();
        if (nivel.equals("Principiante")) {
            preguntas.add(new PreguntaListening(
                    "What is the woman's name?",
                    new String[]{"Mary", "Marie", "Maria", "Sarah"},
                    1
            ));
            preguntas.add(new PreguntaListening(
                    "Where is the woman from?",
                    new String[]{"England", "Ireland", "Slovakia", "Canada"},
                    2
            ));
            preguntas.add(new PreguntaListening(
                    "What is the man's name?",
                    new String[]{"Daniel", "David", "Ben", "John"},
                    2
            ));
        } else if (nivel.equals("Intermedio")) {
            preguntas.add(new PreguntaListening(
                    "What is the main topic of the discussion?",
                    new String[]{
                            "Differences between Earth and Mars",
                            "The history of the Moon",
                            "The planets in the Solar System",
                            "Life in Antarctica"
                    },
                    0
            ));
            preguntas.add(new PreguntaListening(
                    "What is the average temperature on Mars?",
                    new String[]{
                            "Minus 20 degrees",
                            "Minus 55 degrees",
                            "Minus 100 degrees",
                            "Zero degrees"
                    },
                    1
            ));
            preguntas.add(new PreguntaListening(
                    "How far is Mars from the Sun?",
                    new String[]{
                            "150 million kilometres",
                            "780 million kilometres",
                            "228 million kilometres",
                            "50 million kilometres"
                    },
                    2
            ));
            preguntas.add(new PreguntaListening(
                    "What colour is Mars commonly known for?",
                    new String[]{"Blue", "Green", "Yellow", "Red"},
                    3
            ));
            preguntas.add(new PreguntaListening(
                    "How much gravity does Mars have compared with Earth?",
                    new String[]{
                            "38 per cent",
                            "50 per cent",
                            "70 per cent",
                            "100 per cent"
                    },
                    0
            ));
        } else if (nivel.equals("Avanzado")) {
            preguntas.add(new PreguntaListening(
                    "What does the first reviewer think about the sequel?",
                    new String[]{"Excellent", "Awful", "Exciting", "Emotional"},
                    1
            ));
            preguntas.add(new PreguntaListening(
                    "Where was the original film set?",
                    new String[]{"London", "India", "New York", "Paris"},
                    2
            ));
            preguntas.add(new PreguntaListening(
                    "Why does one character travel to India?",
                    new String[]{
                            "She wins a ticket",
                            "She gets a new job",
                            "She visits her family",
                            "She wants to study"
                    },
                    0
            ));
            preguntas.add(new PreguntaListening(
                    "What does the reviewer think about the characters?",
                    new String[]{
                            "They are realistic",
                            "They are interesting",
                            "They are sympathetic",
                            "They do not seem like real people"
                    },
                    3
            ));
            preguntas.add(new PreguntaListening(
                    "Which film does the first reviewer recommend?",
                    new String[]{
                            "Fun in the City",
                            "Twilight Mirror",
                            "Computer World",
                            "India Adventure"
                    },
                    1
            ));
            preguntas.add(new PreguntaListening(
                    "How long had fans been waiting for the second film?",
                    new String[]{
                            "Five years",
                            "Two years",
                            "Ten years",
                            "Twenty years"
                    },
                    2
            ));
            preguntas.add(new PreguntaListening(
                    "What initially worried the second reviewer?",
                    new String[]{
                            "The posters and the actors",
                            "The price of the ticket",
                            "The length of the film",
                            "The location"
                    },
                    0
            ));
            preguntas.add(new PreguntaListening(
                    "What did the second reviewer like about the pace?",
                    new String[]{
                            "It was very slow",
                            "There was no action",
                            "It was confusing",
                            "It moved between the real and computer worlds"
                    },
                    3
            ));
            preguntas.add(new PreguntaListening(
                    "What did the special effects achieve?",
                    new String[]{
                            "They made the film shorter",
                            "They brought the computer world to life",
                            "They changed the actors",
                            "They removed the story"
                    },
                    1
            ));
            preguntas.add(new PreguntaListening(
                    "How did the second reviewer feel about the story and characters?",
                    new String[]{
                            "Emotionally connected",
                            "Disappointed",
                            "Bored",
                            "Confused"
                    },
                    0));}
        return preguntas;}
    public boolean evaluarRespuesta(String respuesta, String correcta) {

        if (respuesta == null || correcta == null) {
            return false;}
        return respuesta.trim().equalsIgnoreCase(correcta.trim());}
    public ResultadoListeningEntity crearResultado(
            String palabra,
            String respuesta,
            String respuestaCorrecta,
            String nivel) {
        ResultadoListeningEntity resultado =
                new ResultadoListeningEntity();
        resultado.palabra = palabra;
        resultado.respuesta = respuesta;
        resultado.correcto = evaluarRespuesta(respuesta, respuestaCorrecta);
        resultado.nivel = nivel;
        resultado.fecha = System.currentTimeMillis();
        return resultado;}
    public int calcularPorcentaje(int correctas, int total) {
        if (total == 0) {
            return 0;}
        return (correctas * 100) / total;}}
