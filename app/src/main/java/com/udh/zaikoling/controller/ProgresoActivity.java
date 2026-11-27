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
    TextView tvCorrectasSemana;
    TextView tvIncorrectasSemana;
    TextView tvPrecisionSemanal;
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
        tvCorrectasSemana = findViewById(R.id.tvCorrectasSemana);
        tvIncorrectasSemana = findViewById(R.id.tvIncorrectasSemana);
        tvPrecisionSemanal = findViewById(R.id.tvPrecisionSemanal);
        db = AppDatabase.getInstance(this);
        progresoService = new ProgresoService();
        executor = Executors.newSingleThreadExecutor();}
    @Override
    protected void onResume() {
        super.onResume();
        if (executor != null && !executor.isShutdown()) {
            cargarEstadisticas();}}
    private void cargarEstadisticas() {

        executor.execute(new Runnable() {
            @Override
            public void run() {
                Calendar hoy = Calendar.getInstance();
                hoy.set(Calendar.HOUR_OF_DAY, 0);
                hoy.set(Calendar.MINUTE, 0);
                hoy.set(Calendar.SECOND, 0);
                hoy.set(Calendar.MILLISECOND, 0);
                long inicioDia = hoy.getTimeInMillis();
                Calendar siguienteDia = (Calendar) hoy.clone();
                siguienteDia.add(Calendar.DAY_OF_MONTH, 1);
                long finDia = siguienteDia.getTimeInMillis();
                Calendar semana = (Calendar) hoy.clone();
                semana.setFirstDayOfWeek(Calendar.MONDAY);
                int diaSemana = semana.get(Calendar.DAY_OF_WEEK);
                int diferencia = (diaSemana - Calendar.MONDAY + 7) % 7;
                semana.add(Calendar.DAY_OF_MONTH, -diferencia);
                long inicioSemana = semana.getTimeInMillis();
                Calendar siguienteSemana = (Calendar) semana.clone();
                siguienteSemana.add(Calendar.WEEK_OF_YEAR, 1);
                long finSemana = siguienteSemana.getTimeInMillis();
                int listeningHoy = db.resultadoListeningDAO()
                        .contarEjerciciosPeriodo(inicioDia, finDia);
                int listeningCorrectosHoy = db.resultadoListeningDAO()
                        .contarCorrectosPeriodo(inicioDia, finDia);
                int listeningIncorrectosHoy = db.resultadoListeningDAO()
                        .contarIncorrectosPeriodo(inicioDia, finDia);
                int tarjetasHoy = db.repasoTarjetaDAO()
                        .contarRepasosPeriodo(inicioDia, finDia);
                int tarjetasRecordadasHoy = db.repasoTarjetaDAO()
                        .contarRecordadosPeriodo(inicioDia, finDia);
                int tarjetasNoRecordadasHoy = db.repasoTarjetaDAO()
                        .contarNoRecordadosPeriodo(inicioDia, finDia);
                int totalHoy = listeningHoy + tarjetasHoy;
                int correctasHoy = listeningCorrectosHoy
                        + tarjetasRecordadasHoy;
                int incorrectasHoy = listeningIncorrectosHoy
                        + tarjetasNoRecordadasHoy;
                int listeningSemana = db.resultadoListeningDAO()
                        .contarEjerciciosPeriodo(inicioSemana, finSemana);
                int listeningCorrectosSemana = db.resultadoListeningDAO()
                        .contarCorrectosPeriodo(inicioSemana, finSemana);
                int listeningIncorrectosSemana = db.resultadoListeningDAO()
                        .contarIncorrectosPeriodo(inicioSemana, finSemana);
                int tarjetasSemana = db.repasoTarjetaDAO()
                        .contarRepasosPeriodo(inicioSemana, finSemana);
                int tarjetasRecordadasSemana = db.repasoTarjetaDAO()
                        .contarRecordadosPeriodo(inicioSemana, finSemana);
                int tarjetasNoRecordadasSemana = db.repasoTarjetaDAO()
                        .contarNoRecordadosPeriodo(inicioSemana, finSemana);
                int totalSemana = listeningSemana + tarjetasSemana;
                int correctasSemana = listeningCorrectosSemana
                        + tarjetasRecordadasSemana;
                int incorrectasSemana = listeningIncorrectosSemana
                        + tarjetasNoRecordadasSemana;
                int porcentajeHoy = progresoService
                        .calcularPorcentajeCorrectas(correctasHoy, totalHoy);
                int precisionSemanal = progresoService
                        .calcularPorcentajeCorrectas(correctasSemana, totalSemana);
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        tvTotalEjercicios.setText(String.valueOf(totalHoy));
                        tvCorrectas.setText(String.valueOf(correctasHoy));
                        tvIncorrectas.setText(String.valueOf(incorrectasHoy));
                        tvPorcentaje.setText(porcentajeHoy + "%");
                        tvEjerciciosSemana.setText(String.valueOf(totalSemana));
                        tvCorrectasSemana.setText(String.valueOf(correctasSemana));
                        tvIncorrectasSemana.setText(String.valueOf(incorrectasSemana));
                        tvPrecisionSemanal.setText(precisionSemanal + "%");}});}});}
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executor != null) {
            executor.shutdown();}}}
