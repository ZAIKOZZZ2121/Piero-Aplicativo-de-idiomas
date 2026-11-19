package com.udh.zaikoling.controller;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.udh.zaikoling.R;
import com.udh.zaikoling.model.AppDatabase;
import com.udh.zaikoling.model.ResultadoListeningEntity;
import com.udh.zaikoling.service.ListeningService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class EjercicioListeningActivity extends AppCompatActivity {
    EditText etRespuesta;
    RadioGroup rgRespuesta;
    CheckBox cbRepetirAudio;
    Button btnEvaluar;
    Button btnReproducir;
    MediaPlayer reproductor;
    AppDatabase db;
    ListeningService listeningService;
    ExecutorService executor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ejercicio_listening);
        etRespuesta = findViewById(R.id.etRespuesta);
        rgRespuesta = findViewById(R.id.rgRespuesta);
        cbRepetirAudio = findViewById(R.id.cbRepetirAudio);
        btnEvaluar = findViewById(R.id.btnEvaluar);
        btnReproducir = findViewById(R.id.btnReproducir);
        db = AppDatabase.getInstance(this);
        listeningService = new ListeningService();
        executor = Executors.newSingleThreadExecutor();
        btnReproducir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (reproductor != null) {
                    reproductor.release();
                    reproductor = null;}
                reproductor = MediaPlayer.create(
                        EjercicioListeningActivity.this,
                        R.raw.hello);
                if (reproductor != null) {
                    reproductor.setLooping(cbRepetirAudio.isChecked());
                    reproductor.start();
                } else {
                    Toast.makeText(
                            EjercicioListeningActivity.this,
                            "No se pudo reproducir el audio",
                            Toast.LENGTH_SHORT
                    ).show();}}});
        btnEvaluar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String respuestaEscrita =
                        etRespuesta.getText().toString().trim();
                if (respuestaEscrita.isEmpty()) {
                    etRespuesta.setError("Escriba su respuesta");
                    etRespuesta.requestFocus();
                    return;}
                int opcionSeleccionada =
                        rgRespuesta.getCheckedRadioButtonId();

                if (opcionSeleccionada == -1) {
                    Toast.makeText(
                            EjercicioListeningActivity.this,
                            "Seleccione una respuesta",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;}
                String respuesta;
                if (opcionSeleccionada == R.id.rbHello) {
                    respuesta = "Hello";
                } else if (opcionSeleccionada == R.id.rbGoodbye) {
                    respuesta = "Goodbye";
                } else {
                    Toast.makeText(
                            EjercicioListeningActivity.this,
                            "Seleccione una opción válida",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;}
                SharedPreferences preferencias =
                        getSharedPreferences(
                                "configuracion_aprendizaje",
                                MODE_PRIVATE);
                String nivel = preferencias.getString(
                        "nivel",
                        "Principiante");
                ResultadoListeningEntity resultado =
                        listeningService.crearResultado(
                                "Hello",
                                respuesta,
                                nivel);
                executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        db.resultadoListeningDAO().insertar(resultado);
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (resultado.correcto) {
                                    Toast.makeText(
                                            EjercicioListeningActivity.this,
                                            "¡Correcto! Hello significa Hola. Resultado guardado.",
                                            Toast.LENGTH_LONG
                                    ).show();
                                } else {
                                    Toast.makeText(
                                            EjercicioListeningActivity.this,
                                            "Respuesta incorrecta. Resultado guardado.",
                                            Toast.LENGTH_LONG
                                    ).show();}}});}});}});}
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (reproductor != null) {
            reproductor.release();
            reproductor = null;}
        executor.shutdown();}}
