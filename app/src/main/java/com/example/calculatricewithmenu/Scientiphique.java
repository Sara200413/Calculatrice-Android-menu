package com.example.calculatricewithmenu;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class Scientiphique extends AppCompatActivity {
    TextView TV;
    EditText screen;
    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
    Button btnC, btnDelet, btnMultiply, btnMoin, btnAdd, btnDevision, btnVergul, btnEqual;
    Button btnSin, btnCos, btnTan, btnCarré;
    LinearLayout linearLayout;

    double nombre1 = 0, nombre2 = 0;
    String operator = null;
    String currentText;
    Boolean IsOperator = false;
    Boolean newNumber = false;
    Snackbar snackbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.scientiphique);
        setTitle("Scientifique");

        // Initialisation
        screen = findViewById(R.id.editScreen);
        TV = findViewById(R.id.TV);
        linearLayout = findViewById(R.id.main);

        btn0 = findViewById(R.id.btn0);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);

        Button[] numberButtons = {btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9};
        for (int i = 0; i < numberButtons.length; i++) {
            int finalI = i;
            numberButtons[i].setOnClickListener(v -> onClickNum(String.valueOf(finalI)));
        }

        btnC = findViewById(R.id.btnC);
        btnC.setOnClickListener(V -> {
            screen.setText("0");
            nombre1 = 0;
            nombre2 = 0;
            operator = null;
            TV.setText("0");
            IsOperator = false;
            newNumber = false;
        });

        btnDelet = findViewById(R.id.btnDelet);
        btnDelet.setOnClickListener(V -> {
            currentText = screen.getText().toString();
            if (!currentText.isEmpty()) {
                if (currentText.length() == 1 || currentText.equals("Error")) {
                    screen.setText("0");
                } else {
                    screen.setText(currentText.substring(0, currentText.length() - 1));
                }
            }
        });

        btnAdd = findViewById(R.id.btnPlus);
        btnAdd.setOnClickListener(V -> onClickOperator("+"));

        btnMoin = findViewById(R.id.btnMoin);
        btnMoin.setOnClickListener(V -> onClickOperator("-"));

        btnDevision = findViewById(R.id.btnDevision);
        btnDevision.setOnClickListener(V -> onClickOperator("/"));

        btnMultiply = findViewById(R.id.btnMultiply);
        btnMultiply.setOnClickListener(V -> onClickOperator("*"));

        btnVergul = findViewById(R.id.btnVergul);
        btnVergul.setOnClickListener(V -> {
            String text = screen.getText().toString();
            if (!text.contains(".")) {
                onClickNum(".");
            }
        });

        btnEqual = findViewById(R.id.btnEqual);
        btnEqual.setOnClickListener(V -> equal());

        // ===== BUTTONS SCIENTIFIQUES ===== //
        btnSin = findViewById(R.id.btnSin);
        btnSin.setOnClickListener(v -> {
            try {
                double value = Double.parseDouble(screen.getText().toString());
                double result = Math.sin(Math.toRadians(value));
                screen.setText(String.valueOf(result));
                TV.setText("sin(" + value + "°)");
                newNumber = true;
            } catch (Exception e) {
                showError("Erreur: Valeur invalide");
            }
        });

        btnCos = findViewById(R.id.btncos);
        btnCos.setOnClickListener(v -> {
            try {
                double value = Double.parseDouble(screen.getText().toString());
                double result = Math.cos(Math.toRadians(value));
                screen.setText(String.valueOf(result));
                TV.setText("cos(" + value + "°)");
                newNumber = true;
            } catch (Exception e) {
                showError("Erreur: Valeur invalide");
            }
        });

        btnTan = findViewById(R.id.btnTan);
        btnTan.setOnClickListener(v -> {
            try {
                double value = Double.parseDouble(screen.getText().toString());
                if (value % 180 == 90) {
                    screen.setText("Error");
                    TV.setText("tan(" + value + "°) undefined");
                    newNumber = true;
                    return;
                }
                double result = Math.tan(Math.toRadians(value));
                screen.setText(String.valueOf(result));
                TV.setText("tan(" + value + "°)");
                newNumber = true;
            } catch (Exception e) {
                showError("Erreur: Valeur invalide");
            }
        });

        btnCarré = findViewById(R.id.btnCarré);
        btnCarré.setOnClickListener(v -> {
            try {
                double value = Double.parseDouble(screen.getText().toString());
                double result = value * value;
                screen.setText(String.valueOf(result));
                TV.setText(value + "²");
                newNumber = true;
            } catch (Exception e) {
                showError("Erreur: Valeur invalide");
            }
        });
    }

    public void onClickNum(String num) {
        currentText = screen.getText().toString();

        if (currentText.equals("Error")) {
            screen.setText(num);
            newNumber = false;
            IsOperator = false;
            return;
        }

        if (newNumber) {
            screen.setText(num);
            newNumber = false;
            IsOperator = false;
        } else if (IsOperator) {
            screen.setText(num);
            IsOperator = false;
        } else if (currentText.equals("0") || currentText.isEmpty()) {
            screen.setText(num);
        } else {
            screen.setText(currentText + num);
        }
    }

    public void onClickOperator(String op) {
        try {
            if (screen.getText().toString().equals("Error")) {
                showError("Effacez l'erreur d'abord");
                return;
            }

            nombre1 = Double.parseDouble(screen.getText().toString());
            operator = op;
            newNumber = true;
            IsOperator = true;
            TV.setText(nombre1 + " " + operator);
        } catch (Exception e) {
            showError("Erreur: Valeur invalide");
        }
    }

    public void equal() {
        try {
            if (operator == null || screen.getText().toString().equals("Error")) {
                showError("Opération incomplète");
                return;
            }

            nombre2 = Double.parseDouble(screen.getText().toString());
            double result = 0;

            switch (operator) {
                case "+":
                    result = nombre1 + nombre2;
                    break;
                case "-":
                    result = nombre1 - nombre2;
                    break;
                case "*":
                    result = nombre1 * nombre2;
                    break;
                case "/":
                    if (nombre2 == 0.0) {
                        screen.setText("Error");
                        TV.setText("Division par 0");
                        newNumber = true;
                        return;
                    }
                    result = nombre1 / nombre2;
                    break;
                default:
                    showError("Opérateur invalide");
                    return;
            }

            screen.setText(String.valueOf(result));
            TV.setText(nombre1 + " " + operator + " " + nombre2 + " =");
            newNumber = true;
            operator = null;

        } catch (Exception e) {
            showError("Erreur de calcul");
        }
    }

    private void showError(String message) {
        snackbar = Snackbar.make(linearLayout, message, Snackbar.LENGTH_SHORT)
                .setBackgroundTint(Color.parseColor("#D32F2F"))
                .setTextColor(Color.WHITE);
        snackbar.show();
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
            Intent intent = new Intent(Scientiphique.this, MainActivity.class);
            startActivity(intent);
            finish();
            return true;
        } else if (id == R.id.Science) {
            snackbar = Snackbar.make(linearLayout, "Calculatrice Scientifique", Snackbar.LENGTH_SHORT)
                    .setBackgroundTint(Color.BLACK)
                    .setTextColor(Color.WHITE);
            snackbar.show();
            return true;
        } else if (id == R.id.temperature) {
            Intent intent = new Intent(Scientiphique.this, temperature.class);
            startActivity(intent);
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}

