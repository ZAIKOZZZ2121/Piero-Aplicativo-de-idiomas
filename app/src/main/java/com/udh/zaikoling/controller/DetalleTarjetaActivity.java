package com.udh.zaikoling.controller;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.udh.zaikoling.R;
public class DetalleTarjetaActivity extends AppCompatActivity {
    TextView tvPalabraDetalle;
    TextView tvTraduccionDetalle;
    TextView tvEjemploDetalle;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_tarjeta);
        tvPalabraDetalle = findViewById(R.id.tvPalabraDetalle);
        tvTraduccionDetalle = findViewById(R.id.tvTraduccionDetalle);
        tvEjemploDetalle = findViewById(R.id.tvEjemploDetalle);
        String palabra = getIntent().getStringExtra("palabra");
        String traduccion = getIntent().getStringExtra("traduccion");
        String ejemplo = getIntent().getStringExtra("ejemplo");
        tvPalabraDetalle.setText(palabra);
        tvTraduccionDetalle.setText(traduccion);
        tvEjemploDetalle.setText(ejemplo);}}
