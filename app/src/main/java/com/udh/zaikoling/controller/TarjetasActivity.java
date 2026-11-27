package com.udh.zaikoling.controller;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.zaikoling.R;
import com.udh.zaikoling.model.AppDatabase;
import com.udh.zaikoling.model.ListaTarjetas;
import com.udh.zaikoling.model.Tarjeta;
import com.udh.zaikoling.model.TarjetaDAO;
import com.udh.zaikoling.model.TarjetaEntity;
import com.udh.zaikoling.view.TarjetaAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class TarjetasActivity extends AppCompatActivity {
    RecyclerView rvTarjetas;
    TarjetaAdapter adaptador;
    AppDatabase db;
    TarjetaDAO tarjetaDAO;
    ExecutorService executor = Executors.newSingleThreadExecutor();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tarjetas);
        rvTarjetas = findViewById(R.id.rvTarjetas);
        rvTarjetas.setLayoutManager(new LinearLayoutManager(this));
        db = AppDatabase.getInstance(this);
        tarjetaDAO = db.tarjetaDAO();
        cargarTarjetas();}
    private void cargarTarjetas() {
        SharedPreferences preferencias = getSharedPreferences(
                "configuracion_aprendizaje",
                MODE_PRIVATE);
        String nivelSeleccionado = preferencias.getString("nivel", "");
        boolean modoRepaso = getIntent().getBooleanExtra(
                "modoRepaso",
                false);
        if (nivelSeleccionado.isEmpty()) {
            Toast.makeText(
                    this,
                    "Primero configure su nivel de aprendizaje",
                    Toast.LENGTH_LONG
            ).show();
            finish();
            return;}
        executor.execute(new Runnable() {
            @Override
            public void run() {
                List<TarjetaEntity> tarjetasBD = tarjetaDAO.listar();
                if (tarjetasBD.isEmpty()) {
                    List<Tarjeta> tarjetasIniciales =
                            ListaTarjetas.obtenerTarjetas();
                    for (Tarjeta tarjeta : tarjetasIniciales) {
                        TarjetaEntity entity = new TarjetaEntity();
                        entity.palabra = tarjeta.getPalabra();
                        entity.traduccion = tarjeta.getTraduccion();
                        entity.ejemplo = tarjeta.getEjemplo();
                        entity.nivel = tarjeta.getNivel();

                        tarjetaDAO.insertar(entity);}}
                List<TarjetaEntity> tarjetasSeleccionadas;
                if (modoRepaso) {
                    long fechaActual = System.currentTimeMillis();
                    tarjetasSeleccionadas =
                            tarjetaDAO.listarTarjetasParaRepasarPorNivel(
                                    fechaActual,
                                    nivelSeleccionado);
                } else {
                    tarjetasSeleccionadas =
                            tarjetaDAO.listarPorNivel(nivelSeleccionado);}
                List<Tarjeta> listaTarjetas = new ArrayList<>();
                for (TarjetaEntity entity : tarjetasSeleccionadas) {
                    Tarjeta tarjeta = new Tarjeta(
                            entity.id,
                            entity.palabra,
                            entity.traduccion,
                            entity.ejemplo,
                            entity.nivel,
                            entity.fechaProximoRepaso);
                    listaTarjetas.add(tarjeta);}
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (listaTarjetas.isEmpty()) {
                            String mensaje;
                            if (modoRepaso) {
                                mensaje = "No tienes palabras pendientes de repaso";
                            } else {
                                mensaje = "No hay tarjetas registradas para este nivel";}
                            Toast.makeText(
                                    TarjetasActivity.this,
                                    mensaje,
                                    Toast.LENGTH_LONG
                            ).show();}
                        adaptador = new TarjetaAdapter(listaTarjetas);
                        rvTarjetas.setAdapter(adaptador);
                    }});}});}
    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();}}
