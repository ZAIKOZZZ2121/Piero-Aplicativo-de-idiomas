package com.udh.zaikoling.controller;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.udh.zaikoling.R;
import com.udh.zaikoling.model.AppDatabase;
import com.udh.zaikoling.model.RepasoTarjetaDAO;
import com.udh.zaikoling.model.RepasoTarjetaEntity;
import com.udh.zaikoling.model.TarjetaDAO;
import com.udh.zaikoling.model.TarjetaEntity;
import com.udh.zaikoling.service.TarjetaService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class DetalleTarjetaActivity extends AppCompatActivity {
    TextView tvPalabraDetalle;
    TextView tvTraduccionDetalle;
    TextView tvEjemploDetalle;
    Button btnMostrarTraduccion;
    Button btnNoRecorde;
    Button btnSiRecorde;
    int idTarjeta;
    AppDatabase db;
    TarjetaDAO tarjetaDAO;
    RepasoTarjetaDAO repasoTarjetaDAO;
    TarjetaService tarjetaService;
    ExecutorService executor = Executors.newSingleThreadExecutor();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_tarjeta);
        tvPalabraDetalle = findViewById(R.id.tvPalabraDetalle);
        tvTraduccionDetalle = findViewById(R.id.tvTraduccionDetalle);
        tvEjemploDetalle = findViewById(R.id.tvEjemploDetalle);
        btnMostrarTraduccion = findViewById(R.id.btnMostrarTraduccion);
        btnNoRecorde = findViewById(R.id.btnNoRecorde);
        btnSiRecorde = findViewById(R.id.btnSiRecorde);
        idTarjeta = getIntent().getIntExtra("id", -1);
        String palabra = getIntent().getStringExtra("palabra");
        String traduccion = getIntent().getStringExtra("traduccion");
        String ejemplo = getIntent().getStringExtra("ejemplo");
        tvPalabraDetalle.setText(palabra);
        tvTraduccionDetalle.setText(traduccion);
        tvEjemploDetalle.setText(ejemplo);
        db = AppDatabase.getInstance(this);
        tarjetaDAO = db.tarjetaDAO();
        repasoTarjetaDAO = db.repasoTarjetaDAO();
        tarjetaService = new TarjetaService();
        btnMostrarTraduccion.setOnClickListener(v -> {
            tvTraduccionDetalle.setVisibility(TextView.VISIBLE);});
        btnNoRecorde.setOnClickListener(v -> registrarResultado(false));
        btnSiRecorde.setOnClickListener(v -> registrarResultado(true));}
    private void registrarResultado(boolean respuestaCorrecta) {
        btnNoRecorde.setEnabled(false);
        btnSiRecorde.setEnabled(false);
        executor.execute(() -> {
            TarjetaEntity tarjeta = tarjetaDAO.buscarPorId(idTarjeta);
            if (tarjeta != null) {
                tarjetaService.registrarRepaso(tarjeta, respuestaCorrecta);
                tarjetaDAO.actualizar(tarjeta);
                RepasoTarjetaEntity repaso = new RepasoTarjetaEntity();
                repaso.idTarjeta = tarjeta.id;
                repaso.palabra = tarjeta.palabra;
                repaso.recordo = respuestaCorrecta;
                repaso.fecha = System.currentTimeMillis();
                repasoTarjetaDAO.insertar(repaso);
                runOnUiThread(() -> {
                    String mensaje;
                    if (respuestaCorrecta) {
                        mensaje = "¡Muy bien! Tu próximo repaso ha sido programado.";
                    } else {
                        mensaje = "Sigue practicando. Volverás a repasar esta palabra.";}
                    Toast.makeText(
                            DetalleTarjetaActivity.this,
                            mensaje,
                            Toast.LENGTH_LONG
                    ).show();
                    finish();});
            } else {
                runOnUiThread(() -> {
                    btnNoRecorde.setEnabled(true);
                    btnSiRecorde.setEnabled(true);
                    Toast.makeText(
                            DetalleTarjetaActivity.this,
                            "No se encontró la tarjeta.",
                            Toast.LENGTH_SHORT
                    ).show();});}});}
    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();}}
