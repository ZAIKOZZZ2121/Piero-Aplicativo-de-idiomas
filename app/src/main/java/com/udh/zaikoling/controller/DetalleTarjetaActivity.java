package com.udh.zaikoling.controller;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.udh.zaikoling.R;
public class DetalleTarjetaActivity extends AppCompatActivity {
    TextView tvPalabraDetalle;
    TextView tvTraduccionDetalle;
    TextView tvEjemploDetalle;
    int idTarjeta;
    String nivelTarjeta;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_tarjeta);
        tvPalabraDetalle = findViewById(R.id.tvPalabraDetalle);
        tvTraduccionDetalle = findViewById(R.id.tvTraduccionDetalle);
        tvEjemploDetalle = findViewById(R.id.tvEjemploDetalle);
        idTarjeta = getIntent().getIntExtra("id", -1);
        String palabra = getIntent().getStringExtra("palabra");
        String traduccion = getIntent().getStringExtra("traduccion");
        String ejemplo = getIntent().getStringExtra("ejemplo");
        nivelTarjeta = getIntent().getStringExtra("nivel");
        tvPalabraDetalle.setText(palabra);
        tvTraduccionDetalle.setText(traduccion);
        tvEjemploDetalle.setText(ejemplo);}}
