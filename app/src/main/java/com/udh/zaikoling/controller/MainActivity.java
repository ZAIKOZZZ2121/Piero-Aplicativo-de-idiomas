package com.udh.zaikoling.controller;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.udh.zaikoling.R;
public class MainActivity extends AppCompatActivity {
    Button btnConfigurar;
    Button btnListening;
    Button btnTarjetas;
    Button btnMisTarjetas;
    Button btnProgreso;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());
                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);
                    return insets;});
        btnConfigurar = findViewById(R.id.btnConfigurar);
        btnConfigurar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(
                        MainActivity.this,
                        ConfigurarAprendizajeActivity.class);
                startActivity(intent);
            }});
        btnListening = findViewById(R.id.btnListening);
        btnListening.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(
                        MainActivity.this,
                        EjercicioListeningActivity.class);
                startActivity(intent);}});
        btnTarjetas = findViewById(R.id.btnTarjetas);
        btnTarjetas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(
                        MainActivity.this,
                        TarjetasActivity.class);
                startActivity(intent);}});
        btnMisTarjetas = findViewById(R.id.btnMisTarjetas);
        btnMisTarjetas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(
                        MainActivity.this,
                        GestionarTarjetasActivity.class);
                startActivity(intent);}});
        btnProgreso = findViewById(R.id.btnProgreso);

        btnProgreso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(
                        MainActivity.this,
                        ProgresoActivity.class);
                startActivity(intent);}});}}