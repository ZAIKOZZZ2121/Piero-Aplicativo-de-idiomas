package com.udh.zaikoling.controller;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.udh.zaikoling.R;
import com.udh.zaikoling.model.AppDatabase;
import com.udh.zaikoling.service.ProgresoService;
import java.util.Calendar;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class ProgresoActivity extends AppCompatActivity {
    TextView tvTotalEjercicios;
    TextView tvCorrectas;
    TextView tvIncorrectas;
    TextView tvPorcentaje;
    TextView tvEjerciciosSemana;
    AppDatabase db;
    ProgresoService progresoService;
    ExecutorService executor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progreso);
        tvTotalEjercicios = findViewById(R.id.tvTotalEjercicios);
        tvCorrectas = findViewById(R.id.tvCorrectas);
        tvIncorrectas = findViewById(R.id.tvIncorrectas);
        tvPorcentaje = findViewById(R.id.tvPorcentaje);
        tvEjerciciosSemana = findViewById(R.id.tvEjerciciosSemana);
        db = AppDatabase.getInstance(this);
        progresoService = new ProgresoService();
        executor = Executors.newSingleThreadExecutor();
        cargarEstadisticas();}
    private void cargarEstadisticas() {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                int total = db.resultadoListeningDAO().contarEjercicios();
                int correctas = db.resultadoListeningDAO().contarCorrectos();
                int incorrectas = db.resultadoListeningDAO().contarIncorrectos();
                Calendar calendario = Calendar.getInstance();
                calendario.setFirstDayOfWeek(Calendar.MONDAY);
                calendario.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
                calendario.set(Calendar.HOUR_OF_DAY, 0);
                calendario.set(Calendar.MINUTE, 0);
                calendario.set(Calendar.SECOND, 0);
                calendario.set(Calendar.MILLISECOND, 0);
                long fechaInicio = calendario.getTimeInMillis();
                calendario.add(Calendar.WEEK_OF_YEAR, 1);
                long fechaFin = calendario.getTimeInMillis();
                int ejerciciosSemana = db.resultadoListeningDAO()
                        .contarEjerciciosPeriodo(fechaInicio, fechaFin);
                int porcentaje = progresoService
                        .calcularPorcentajeCorrectas(correctas, total);
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        tvTotalEjercicios.setText(String.valueOf(total));
                        tvCorrectas.setText(String.valueOf(correctas));
                        tvIncorrectas.setText(String.valueOf(incorrectas));
                        tvPorcentaje.setText(porcentaje + "%");
                        tvEjerciciosSemana.setText(
                                "Ejercicios realizados: " + ejerciciosSemana);}});}});}
    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();}}
