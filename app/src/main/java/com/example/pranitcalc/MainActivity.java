package com.example.pranitcalc;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean newInput = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);

        int[] allButtonIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                              R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
                              R.id.btnDot, R.id.btnAdd, R.id.btnSub, R.id.btnMul,
                              R.id.btnDiv, R.id.btnEquals, R.id.btnClear};
        int[] palette = {0xFFFF6B6B, 0xFFFF9F43, 0xFFFFD93D, 0xFF6BCB77, 0xFF4D96FF,
                         0xFFB983FF, 0xFFFF6FD8, 0xFF00C9FF, 0xFF43E97B, 0xFFFA8231,
                         0xFF778CA3, 0xFFFC5C7D, 0xFF6A3093, 0xFF11998E, 0xFFFC4A1A,
                         0xFF56CCF2, 0xFFF093FB};
        Random rng = new Random();
        for (int id : allButtonIds) {
            int color = palette[rng.nextInt(palette.length)];
            ((Button) findViewById(id)).setBackgroundTintList(ColorStateList.valueOf(color));
        }

        int[] digitIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                          R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        for (int id : digitIds) {
            findViewById(id).setOnClickListener(this::onDigit);
        }

        findViewById(R.id.btnDot).setOnClickListener(this::onDot);
        findViewById(R.id.btnAdd).setOnClickListener(v -> onOperator("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> onOperator("−"));
        findViewById(R.id.btnMul).setOnClickListener(v -> onOperator("×"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> onOperator("÷"));
        findViewById(R.id.btnEquals).setOnClickListener(v -> onEquals());
        findViewById(R.id.btnClear).setOnClickListener(v -> onClear());
    }

    private void onDigit(View v) {
        String digit = ((Button) v).getText().toString();
        if (newInput) {
            display.setText(digit);
            newInput = false;
        } else {
            String current = display.getText().toString();
            display.setText(current.equals("0") ? digit : current + digit);
        }
    }

    private void onDot(View v) {
        if (newInput) {
            display.setText("0.");
            newInput = false;
            return;
        }
        String current = display.getText().toString();
        if (!current.contains(".")) {
            display.setText(current + ".");
        }
    }

    private void onOperator(String op) {
        firstNumber = Double.parseDouble(display.getText().toString());
        operator = op;
        newInput = true;
    }

    private void onEquals() {
        if (operator.isEmpty()) return;
        double second = Double.parseDouble(display.getText().toString());
        double result;
        switch (operator) {
            case "+": result = firstNumber + second; break;
            case "−": result = firstNumber - second; break;
            case "×": result = firstNumber * second; break;
            case "÷":
                if (second == 0) { display.setText("Error"); operator = ""; newInput = true; return; }
                result = firstNumber / second; break;
            default: return;
        }
        display.setText(formatResult(result));
        operator = "";
        newInput = true;
    }

    private void onClear() {
        display.setText("0");
        firstNumber = 0;
        operator = "";
        newInput = true;
    }

    private String formatResult(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
