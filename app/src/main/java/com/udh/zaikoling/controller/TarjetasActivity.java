package com.udh.zaikoling.controller;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.zaikoling.R;
import com.udh.zaikoling.model.ListaTarjetas;
import com.udh.zaikoling.model.Tarjeta;
import com.udh.zaikoling.view.TarjetaAdapter;
import java.util.List;
public class TarjetasActivity extends AppCompatActivity {
    RecyclerView rvTarjetas;
    TarjetaAdapter adaptador;
    List<Tarjeta> listaTarjetas;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tarjetas);
        rvTarjetas = findViewById(R.id.rvTarjetas);
        rvTarjetas.setLayoutManager(new LinearLayoutManager(this));
        listaTarjetas = ListaTarjetas.obtenerTarjetas();
        adaptador = new TarjetaAdapter(listaTarjetas);
        rvTarjetas.setAdapter(adaptador);}}
