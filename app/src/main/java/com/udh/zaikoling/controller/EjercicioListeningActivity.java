package com.udh.zaikoling.controller;
import android.os.Bundle;
import android.media.MediaPlayer;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.udh.zaikoling.R;
public class EjercicioListeningActivity extends AppCompatActivity {
    EditText etRespuesta;
    RadioGroup rgRespuesta;
    CheckBox cbRepetirAudio;
    Button btnEvaluar;
    Button btnReproducir;
    MediaPlayer reproductor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ejercicio_listening);
        etRespuesta = findViewById(R.id.etRespuesta);
        rgRespuesta = findViewById(R.id.rgRespuesta);
        cbRepetirAudio = findViewById(R.id.cbRepetirAudio);
        btnEvaluar = findViewById(R.id.btnEvaluar);
        btnReproducir = findViewById(R.id.btnReproducir);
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
                    Toast.makeText(EjercicioListeningActivity.this,
                            "No se pudo reproducir el audio",
                            Toast.LENGTH_SHORT).show();}}});
        btnEvaluar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String respuesta = etRespuesta.getText().toString().trim();
                if (respuesta.isEmpty()) {
                    etRespuesta.setError("Escriba su respuesta");
                    etRespuesta.requestFocus();
                    return;}
                if (rgRespuesta.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(EjercicioListeningActivity.this,
                            "Seleccione una respuesta",
                            Toast.LENGTH_SHORT).show();
                    return;}
                int opcion = rgRespuesta.getCheckedRadioButtonId();

                if (opcion == R.id.rbHello) {
                    Toast.makeText(EjercicioListeningActivity.this,
                            "¡Correcto! Hello significa Hola",
                            Toast.LENGTH_LONG).show();
                } else if (opcion == R.id.rbGoodbye) {
                    Toast.makeText(EjercicioListeningActivity.this,
                            "Incorrecto. Inténtalo nuevamente",
                            Toast.LENGTH_LONG).show();}}});}
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (reproductor != null) {
            reproductor.release();
            reproductor = null;}}}
