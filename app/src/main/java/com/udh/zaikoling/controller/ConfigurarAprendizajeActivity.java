package com.udh.zaikoling.controller;
import com.udh.zaikoling.R;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class ConfigurarAprendizajeActivity extends AppCompatActivity {
    EditText etNombre;
    Spinner spIdioma;
    RadioGroup rgNivel;
    CheckBox cbRepaso;
    Button btnGuardarConfiguracion;
    SharedPreferences preferencias;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_configurar_aprendizaje);
        etNombre = findViewById(R.id.etNombre);
        spIdioma = findViewById(R.id.spIdioma);
        rgNivel = findViewById(R.id.rgNivel);
        cbRepaso = findViewById(R.id.cbRepaso);
        btnGuardarConfiguracion = findViewById(R.id.btnGuardarConfiguracion);
        preferencias = getSharedPreferences(
                "configuracion_aprendizaje",
                MODE_PRIVATE);
        cargarConfiguracion();
        btnGuardarConfiguracion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = etNombre.getText().toString().trim();
                if (nombre.isEmpty()) {
                    etNombre.setError("Ingrese su nombre");
                    etNombre.requestFocus();
                    return;}
                if (spIdioma.getSelectedItemPosition() == 0) {
                    Toast.makeText(
                            ConfigurarAprendizajeActivity.this,
                            "Seleccione un idioma",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;}
                int idNivel = rgNivel.getCheckedRadioButtonId();
                if (idNivel == -1) {
                    Toast.makeText(
                            ConfigurarAprendizajeActivity.this,
                            "Seleccione su nivel de aprendizaje",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;}
                String idioma = spIdioma.getSelectedItem().toString();
                String nivel = "";
                if (idNivel == R.id.rbPrincipiante) {
                    nivel = "Principiante";
                } else if (idNivel == R.id.rbIntermedio) {
                    nivel = "Intermedio";
                } else if (idNivel == R.id.rbAvanzado) {
                    nivel = "Avanzado";}
                boolean deseaRepasar = cbRepaso.isChecked();
                SharedPreferences.Editor editor = preferencias.edit();
                editor.putString("nombre", nombre);
                editor.putString("idioma", idioma);
                editor.putInt(
                        "posicionIdioma",
                        spIdioma.getSelectedItemPosition());
                editor.putString("nivel", nivel);
                editor.putInt("idNivel", idNivel);
                editor.putBoolean("repaso", deseaRepasar);
                editor.apply();
                Intent intent = new Intent(
                        ConfigurarAprendizajeActivity.this,
                        TarjetasActivity.class);
                intent.putExtra("modoRepaso", deseaRepasar);
                startActivity(intent);}});}
    private void cargarConfiguracion() {
        String nombre = preferencias.getString("nombre", "");
        int posicionIdioma = preferencias.getInt("posicionIdioma", 0);
        int idNivel = preferencias.getInt("idNivel", -1);
        boolean repaso = preferencias.getBoolean("repaso", false);
        etNombre.setText(nombre);
        spIdioma.setSelection(posicionIdioma);
        if (idNivel != -1) {
            rgNivel.check(idNivel);}
        cbRepaso.setChecked(repaso);}}
