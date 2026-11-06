package com.udh.zaikoling.controller;
import com.udh.zaikoling.R;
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
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_configurar_aprendizaje);
        etNombre = findViewById(R.id.etNombre);
        spIdioma = findViewById(R.id.spIdioma);
        rgNivel = findViewById(R.id.rgNivel);
        cbRepaso = findViewById(R.id.cbRepaso);
        btnGuardarConfiguracion = findViewById(R.id.btnGuardarConfiguracion);
        btnGuardarConfiguracion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = etNombre.getText().toString().trim();
                if (nombre.isEmpty()) {
                    etNombre.setError("Ingrese su nombre");
                    etNombre.requestFocus();
                    return;}
                if (spIdioma.getSelectedItemPosition() == 0) {
                    Toast.makeText(ConfigurarAprendizajeActivity.this,
                            "Seleccione un idioma",
                            Toast.LENGTH_SHORT).show();return;}
                if (rgNivel.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(ConfigurarAprendizajeActivity.this,
                            "Seleccione su nivel de aprendizaje",
                            Toast.LENGTH_SHORT).show();return;}
                String idioma = spIdioma.getSelectedItem().toString();
                Toast.makeText(ConfigurarAprendizajeActivity.this,
                        "Configuración completada para " + nombre,
                        Toast.LENGTH_LONG).show();}});}}
