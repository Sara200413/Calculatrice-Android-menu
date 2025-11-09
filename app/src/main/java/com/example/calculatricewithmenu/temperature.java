package com.example.calculatricewithmenu;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class temperature extends AppCompatActivity {

    EditText inputTemp;
    TextView resultTemp;
    Spinner spinnerFrom, spinnerTo;
    Button btnConvert, btnClear;

    String[] units = {"Celsius", "Fahrenheit", "Kelvin"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.temperature);
        setTitle("Convertisseur Température");

        // Initialisation
        inputTemp = findViewById(R.id.inputTemp);
        resultTemp = findViewById(R.id.resultTemp);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        btnConvert = findViewById(R.id.btnConvert);
        btnClear = findViewById(R.id.btnClear);

        // Setup Spinners
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, units);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);

        // Convert Button
        btnConvert.setOnClickListener(v -> convertTemperature());

        // Clear Button
        btnClear.setOnClickListener(v -> {
            inputTemp.setText("");
            resultTemp.setText("0");
        });
    }

    private void convertTemperature() {
        String input = inputTemp.getText().toString();
        if (input.isEmpty()) {
            resultTemp.setText("Entrez une valeur!");
            return;
        }

        try {
            double value = Double.parseDouble(input);
            String from = spinnerFrom.getSelectedItem().toString();
            String to = spinnerTo.getSelectedItem().toString();

            double result = convert(value, from, to);
            resultTemp.setText(String.format("%.2f %s", result, to));

        } catch (Exception e) {
            resultTemp.setText("Erreur!");
        }
    }

    private double convert(double value, String from, String to) {
        // Convert to Celsius first
        double celsius = value;

        if (from.equals("Fahrenheit")) {
            celsius = (value - 32) * 5 / 9;
        } else if (from.equals("Kelvin")) {
            celsius = value - 273.15;
        }

        // Convert from Celsius to target
        if (to.equals("Celsius")) {
            return celsius;
        } else if (to.equals("Fahrenheit")) {
            return (celsius * 9 / 5) + 32;
        } else if (to.equals("Kelvin")) {
            return celsius + 273.15;
        }

        return celsius;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.standard) {
            Intent intent = new Intent(temperature.this, MainActivity.class);
            startActivity(intent);
            finish();
            return true;
        } else if (id == R.id.Science) {
            Intent intent = new Intent(temperature.this, Scientiphique.class);
            startActivity(intent);
            finish();
            return true;
        } else if (id == R.id.temperature) {
            // Deja f Temperature
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}