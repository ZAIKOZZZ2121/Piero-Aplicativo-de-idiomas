package com.udh.zaikoling.controller;
import android.os.Bundle;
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
                Toast.makeText(EjercicioListeningActivity.this,
                        "Ejercicio de escucha de ejemplo",
                        Toast.LENGTH_SHORT).show();}});
        btnEvaluar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String respuesta = etRespuesta.getText().toString().trim();
                if (respuesta.isEmpty()) {
                    etRespuesta.setError("Escriba su respuesta");
                    etRespuesta.requestFocus();return;}
                if (rgRespuesta.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(EjercicioListeningActivity.this,
                            "Seleccione una respuesta",
                            Toast.LENGTH_SHORT).show();
                    return;}
                Toast.makeText(EjercicioListeningActivity.this,
                        "Respuesta registrada correctamente",
                        Toast.LENGTH_LONG).show();}});}}