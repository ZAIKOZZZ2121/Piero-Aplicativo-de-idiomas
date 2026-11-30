package com.udh.zaikoling.controller;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.udh.zaikoling.R;
import com.udh.zaikoling.model.AppDatabase;
import com.udh.zaikoling.model.ResultadoListeningEntity;
import com.udh.zaikoling.service.ListeningService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class EjercicioListeningActivity extends AppCompatActivity {
    TextView tvNumeroPregunta;
    TextView tvPregunta;
    TextView tvResultado;
    RadioGroup rgRespuesta;
    RadioButton rbHello;
    RadioButton rbGoodbye;
    RadioButton rbThankYou;
    RadioButton rbPlease;
    Button btnEvaluar;
    Button btnReproducir;
    Button btnRepetirEjercicio;
    MediaPlayer reproductor;
    AppDatabase db;
    ListeningService listeningService;
    ExecutorService executor;
    String nivel;
    int preguntaActual = 0;
    int correctas = 0;
    int incorrectas = 0;
    boolean evaluacionTerminada = false;
    List<ListeningService.PreguntaListening> preguntas;
    List<ResultadoListeningEntity> resultados;
    RadioButton[] opciones;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ejercicio_listening);
        tvNumeroPregunta = findViewById(R.id.tvNumeroPregunta);
        tvPregunta = findViewById(R.id.tvPregunta);
        tvResultado = findViewById(R.id.tvResultado);
        rgRespuesta = findViewById(R.id.rgRespuesta);
        rbHello = findViewById(R.id.rbHello);
        rbGoodbye = findViewById(R.id.rbGoodbye);
        rbThankYou = findViewById(R.id.rbThankYou);
        rbPlease = findViewById(R.id.rbPlease);
        btnEvaluar = findViewById(R.id.btnEvaluar);
        btnReproducir = findViewById(R.id.btnReproducir);
        btnRepetirEjercicio = findViewById(R.id.btnRepetirEjercicio);
        opciones = new RadioButton[]{
                rbHello, rbGoodbye, rbThankYou, rbPlease};
        db = AppDatabase.getInstance(this);
        listeningService = new ListeningService();
        executor = Executors.newSingleThreadExecutor();
        resultados = new ArrayList<>();
        SharedPreferences preferencias = getSharedPreferences(
                "configuracion_aprendizaje",
                MODE_PRIVATE);
        nivel = preferencias.getString("nivel", "Principiante");
        preguntas = listeningService.obtenerPreguntas(nivel);
        if (preguntas.isEmpty()) {
            Toast.makeText(
                    this,
                    "No hay preguntas disponibles para este nivel",
                    Toast.LENGTH_LONG
            ).show();
            finish();
            return;}
        mostrarPregunta();
        btnReproducir.setOnClickListener(v -> reproducirAudio());
        btnRepetirEjercicio.setOnClickListener(v -> {
            reproducirAudio();
            Toast.makeText(
                    this,
                    "Repitiendo el audio desde el inicio",
                    Toast.LENGTH_SHORT
            ).show();});
        btnEvaluar.setOnClickListener(v -> evaluarRespuesta());}
    private void mostrarPregunta() {
        if (preguntaActual >= preguntas.size()) {
            mostrarResultadoFinal();
            return;}
        ListeningService.PreguntaListening pregunta =
                preguntas.get(preguntaActual);
        tvNumeroPregunta.setText(
                "Pregunta " + (preguntaActual + 1) +
                        " de " + preguntas.size());
        tvPregunta.setText(pregunta.enunciado);
        rgRespuesta.clearCheck();
        for (int i = 0; i < opciones.length; i++) {

            opciones[i].setText(
                    (char) ('A' + i) + ". " + pregunta.alternativas[i]);
            opciones[i].setVisibility(View.VISIBLE);}
        btnEvaluar.setText("Comprobar respuesta");}
    private void reproducirAudio() {
        liberarReproductor();
        int audio;
        if (nivel.equals("Principiante")) {
            audio = R.raw.basico;
        } else if (nivel.equals("Intermedio")) {
            audio = R.raw.intermedio;
        } else {
            audio = R.raw.avanzado;}
        reproductor = MediaPlayer.create(this, audio);
        if (reproductor != null) {
            reproductor.setLooping(false);
            reproductor.start();
        } else {
            Toast.makeText(
                    this,
                    "No se pudo reproducir el audio",
                    Toast.LENGTH_SHORT).show();}}
    private void evaluarRespuesta() {
        if (evaluacionTerminada) {
            return;}
        int seleccion = rgRespuesta.getCheckedRadioButtonId();
        if (seleccion == -1) {
            Toast.makeText(
                    this,
                    "Seleccione una alternativa",
                    Toast.LENGTH_SHORT
            ).show();
            return;}
        int indiceSeleccionado = -1;
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].getId() == seleccion) {
                indiceSeleccionado = i;
                break;}}
        if (indiceSeleccionado == -1) {
            return;}
        ListeningService.PreguntaListening pregunta =
                preguntas.get(preguntaActual);
        String respuesta =
                pregunta.alternativas[indiceSeleccionado];
        String respuestaCorrecta =
                pregunta.alternativas[pregunta.respuestaCorrecta];
        ResultadoListeningEntity resultado =
                listeningService.crearResultado(
                        pregunta.enunciado,
                        respuesta,
                        respuestaCorrecta,
                        nivel);
        resultados.add(resultado);
        if (resultado.correcto) {
            correctas++;
        } else {
            incorrectas++;}
        Toast.makeText(
                this,
                resultado.correcto ?
                        "¡Respuesta correcta!" :
                        "Respuesta incorrecta",
                Toast.LENGTH_SHORT
        ).show();
        preguntaActual++;
        if (preguntaActual < preguntas.size()) {
            mostrarPregunta();
        } else {
            mostrarResultadoFinal();}}
    private void mostrarResultadoFinal() {
        if (evaluacionTerminada) {
            return;}
        evaluacionTerminada = true;
        liberarReproductor();
        int total = preguntas.size();
        int porcentaje =
                listeningService.calcularPorcentaje(correctas, total);
        tvNumeroPregunta.setText("Ejercicio terminado");
        tvPregunta.setVisibility(View.GONE);
        rgRespuesta.setVisibility(View.GONE);
        btnEvaluar.setVisibility(View.GONE);
        btnReproducir.setVisibility(View.GONE);
        btnRepetirEjercicio.setVisibility(View.GONE);
        tvResultado.setVisibility(View.VISIBLE);
        tvResultado.setText(
                "RESULTADO FINAL\n\n" +
                        "Nivel: " + nivel + "\n\n" +
                        "Total de preguntas: " + total + "\n" +
                        "Correctas: " + correctas + "\n" +
                        "Incorrectas: " + incorrectas + "\n\n" +
                        "Porcentaje: " + porcentaje + "%");
        guardarResultados();}
    private void guardarResultados() {
        btnEvaluar.setEnabled(false);
        executor.execute(() -> {
            for (ResultadoListeningEntity resultado : resultados) {
                db.resultadoListeningDAO().insertar(resultado);}
            runOnUiThread(() -> {
                Toast.makeText(
                        EjercicioListeningActivity.this,
                        "Resultados guardados correctamente",
                        Toast.LENGTH_LONG
                ).show();});});}
    private void liberarReproductor() {
        if (reproductor != null) {
            if (reproductor.isPlaying()) {
                reproductor.stop();}
            reproductor.release();
            reproductor = null;}}
    @Override
    protected void onDestroy() {
        liberarReproductor();
        if (executor != null) {
            executor.shutdown();}
        super.onDestroy();}}
