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

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {
    TextView TV;
    EditText screen;
    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
    Button btnC, btnDelet, btnMultiply, btnMoin, btnAdd, btnDevision, btnVergul, btnEqual;

    double nombre1 = 0, nombre2 = 0;
    String operator = null;
    String currentText;
    Boolean IsOperator = false;
    Boolean newNumber = false;
    Snackbar snackbar;
    LinearLayout linearLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Liaison avec XML
        screen = findViewById(R.id.editScreen);
        TV = findViewById(R.id.TV);
        linearLayout = findViewById(R.id.main);

        btnEqual = findViewById(R.id.btnEqual);
        btnEqual.setOnClickListener(V -> equal());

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

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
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
                showError("Effacez l'erreur d'abord (C)");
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
            if (operator == null) {
                showError("Choisissez une opération d'abord");
                return;
            }

            if (screen.getText().toString().equals("Error")) {
                showError("Effacez l'erreur d'abord (C)");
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
                        operator = null;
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

        } catch (NumberFormatException e) {
            showError("Erreur: Entrez un nombre valide");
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
            snackbar = Snackbar.make(linearLayout, "Calculatrice Standard", Snackbar.LENGTH_SHORT)
                    .setBackgroundTint(Color.BLACK)
                    .setTextColor(Color.WHITE);
            snackbar.show();
            return true;
        }

        if (id == R.id.Science) {
            Intent intent = new Intent(MainActivity.this, Scientiphique.class);
            startActivity(intent);
            return true;
        }

        if (id == R.id.temperature) {
            Intent intent = new Intent(MainActivity.this, temperature.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}

