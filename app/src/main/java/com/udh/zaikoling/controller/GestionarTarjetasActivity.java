package com.udh.zaikoling.controller;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import android.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.zaikoling.R;
import com.udh.zaikoling.model.AppDatabase;
import com.udh.zaikoling.model.Tarjeta;
import com.udh.zaikoling.model.TarjetaDAO;
import com.udh.zaikoling.model.TarjetaEntity;
import com.udh.zaikoling.service.TarjetaService;
import com.udh.zaikoling.view.TarjetaGestionAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GestionarTarjetasActivity extends AppCompatActivity
        implements TarjetaGestionAdapter.OnTarjetaListener {
    private EditText etPalabra, etTraduccion, etEjemplo;
    private Spinner spNivelTarjeta;
    private RecyclerView rvMisTarjetas;
    private Button btnGuardarTarjeta, btnLimpiarFormulario;
    private TarjetaDAO tarjetaDAO;
    private TarjetaGestionAdapter adapter;
    private List<Tarjeta> listaTarjetas;
    private ExecutorService executor;
    private TarjetaService tarjetaService;
    private int idTarjetaEditar = -1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestionar_tarjetas);

        etPalabra = findViewById(R.id.etPalabra);
        etTraduccion = findViewById(R.id.etTraduccion);
        etEjemplo = findViewById(R.id.etEjemplo);
        spNivelTarjeta = findViewById(R.id.spNivelTarjeta);
        rvMisTarjetas = findViewById(R.id.rvMisTarjetas);
        btnGuardarTarjeta = findViewById(R.id.btnGuardarTarjeta);
        btnLimpiarFormulario = findViewById(R.id.btnLimpiarFormulario);
        executor = Executors.newSingleThreadExecutor();
        tarjetaService = new TarjetaService();
        AppDatabase db = AppDatabase.getInstance(this);
        tarjetaDAO = db.tarjetaDAO();
        String[] niveles = {
                "Principiante",
                "Intermedio",
                "Avanzado"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                niveles);
        spinnerAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        spNivelTarjeta.setAdapter(spinnerAdapter);
        rvMisTarjetas.setLayoutManager(
                new LinearLayoutManager(this));
        listaTarjetas = new ArrayList<>();
        adapter = new TarjetaGestionAdapter(listaTarjetas, this);
        rvMisTarjetas.setAdapter(adapter);
        btnGuardarTarjeta.setOnClickListener(v -> guardarTarjeta());
        btnLimpiarFormulario.setOnClickListener(v -> limpiarFormulario());
        listarTarjetas();}
    private void guardarTarjeta() {
        String palabra = etPalabra.getText().toString().trim();
        String traduccion = etTraduccion.getText().toString().trim();
        String ejemplo = etEjemplo.getText().toString().trim();
        String nivel = spNivelTarjeta.getSelectedItem().toString();
        String mensaje = tarjetaService.validarTarjeta(
                palabra,
                traduccion,
                nivel);
        if (mensaje != null) {
            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
            return;}
        final int idEditar = idTarjetaEditar;
        TarjetaEntity tarjeta = new TarjetaEntity();
        tarjeta.palabra = palabra;
        tarjeta.traduccion = traduccion;
        tarjeta.ejemplo = ejemplo;
        tarjeta.nivel = nivel;
        executor.execute(() -> {
            List<TarjetaEntity> datos = tarjetaDAO.listar();
            boolean duplicado = tarjetaService.existeDuplicado(
                    palabra,
                    nivel,
                    datos,
                    idEditar);
            if (duplicado) {
                runOnUiThread(() -> {
                    Toast.makeText(
                            this,
                            "Esta palabra ya existe en ese nivel.",
                            Toast.LENGTH_SHORT
                    ).show();});return;}
            if (idEditar == -1) {
                tarjetaDAO.insertar(tarjeta);
            } else {

                tarjeta.id = idEditar;
                tarjetaDAO.actualizar(tarjeta);
            }
            runOnUiThread(() -> {
                if (idEditar == -1) {
                    Toast.makeText(
                            this,
                            "Tarjeta registrada correctamente",
                            Toast.LENGTH_SHORT
                    ).show();
                } else {
                    Toast.makeText(
                            this,
                            "Tarjeta actualizada correctamente",
                            Toast.LENGTH_SHORT
                    ).show();}
                limpiarFormulario();
                listarTarjetas();});});}
    private void listarTarjetas() {
        executor.execute(() -> {
            List<TarjetaEntity> datos = tarjetaDAO.listar();
            List<Tarjeta> nuevaLista = new ArrayList<>();
            for (TarjetaEntity item : datos) {
                Tarjeta tarjeta = new Tarjeta(
                        item.id,
                        item.palabra,
                        item.traduccion,
                        item.ejemplo,
                        item.nivel);
                nuevaLista.add(tarjeta);}
            runOnUiThread(() -> {
                listaTarjetas.clear();
                listaTarjetas.addAll(nuevaLista);
                adapter.notifyDataSetChanged();});});}
    @Override
    public void onEditar(Tarjeta tarjeta) {
        idTarjetaEditar = tarjeta.getId();
        etPalabra.setText(tarjeta.getPalabra());
        etTraduccion.setText(tarjeta.getTraduccion());
        etEjemplo.setText(tarjeta.getEjemplo());
        String nivel = tarjeta.getNivel();
        if (nivel != null) {
            int posicion = 0;
            if (nivel.equals("Intermedio")) {
                posicion = 1;
            } else if (nivel.equals("Avanzado")) {
                posicion = 2;}
            spNivelTarjeta.setSelection(posicion);}
        btnGuardarTarjeta.setText("Actualizar");
        Toast.makeText(
                this,
                "Modifica los datos y presiona Actualizar",
                Toast.LENGTH_SHORT
        ).show();}
    @Override
    public void onEliminar(Tarjeta tarjeta) {

        new AlertDialog.Builder(this)
                .setTitle("Eliminar tarjeta")
                .setMessage("¿Deseas eliminar la palabra "
                        + tarjeta.getPalabra() + "?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    TarjetaEntity entidad = new TarjetaEntity();
                    entidad.id = tarjeta.getId();
                    entidad.palabra = tarjeta.getPalabra();
                    entidad.traduccion = tarjeta.getTraduccion();
                    entidad.ejemplo = tarjeta.getEjemplo();
                    entidad.nivel = tarjeta.getNivel();
                    executor.execute(() -> {
                        tarjetaDAO.eliminar(entidad);
                        runOnUiThread(() -> {
                            Toast.makeText(
                                    this,
                                    "Tarjeta eliminada",
                                    Toast.LENGTH_SHORT
                            ).show();
                            if (idTarjetaEditar == tarjeta.getId()) {
                                limpiarFormulario();
                            }
                            listarTarjetas();});});})
                .setNegativeButton("Cancelar", null)
                .show();
    }
    private void limpiarFormulario() {
        etPalabra.setText("");
        etTraduccion.setText("");
        etEjemplo.setText("");
        spNivelTarjeta.setSelection(0);
        idTarjetaEditar = -1;
        btnGuardarTarjeta.setText("Guardar");}
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executor != null) {
            executor.shutdown();}}}
