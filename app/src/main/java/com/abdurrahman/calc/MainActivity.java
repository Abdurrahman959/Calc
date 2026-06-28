package com.abdurrahman.calc;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private TextView tvFormula, tvResult;
    private String currentInput = "";
    private String operator = "";
    private double firstValue = Double.NaN;
    private double secondValue;
    private DecimalFormat decimalFormat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvFormula = findViewById(R.id.tvFormula);
        tvResult = findViewById(R.id.tvResult);
        decimalFormat = new DecimalFormat("#.##########");

        setNumericOnClickListener();
        setOperatorOnClickListener();
        setScientificOnClickListener();

        findViewById(R.id.btnPi).setOnClickListener(v -> {
            currentInput = String.valueOf(Math.PI);
            tvResult.setText(currentInput);
        });

        findViewById(R.id.btnAC).setOnClickListener(v -> {
            firstValue = Double.NaN;
            secondValue = Double.NaN;
            currentInput = "";
            operator = "";
            tvFormula.setText("");
            tvResult.setText("0");
        });

        findViewById(R.id.btnDelete).setOnClickListener(v -> {
            if (currentInput.length() > 0) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                tvResult.setText(currentInput.isEmpty() ? "0" : currentInput);
            }
        });

        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            calculate();
            operator = "";
            firstValue = Double.NaN;
            currentInput = tvResult.getText().toString();
        });

        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (!currentInput.contains(".")) {
                currentInput += ".";
                tvResult.setText(currentInput);
            }
        });

        findViewById(R.id.btnPercent).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double val = Double.parseDouble(currentInput) / 100;
                currentInput = decimalFormat.format(val);
                tvResult.setText(currentInput);
            }
        });

        findViewById(R.id.btnAdvanced).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdvancedActivity.class);
            startActivity(intent);
        });
    }

    private void setNumericOnClickListener() {
        View.OnClickListener listener = v -> {
            MaterialButton button = (MaterialButton) v;
            currentInput += button.getText().toString();
            tvResult.setText(currentInput);
        };

        findViewById(R.id.btn0).setOnClickListener(listener);
        findViewById(R.id.btn1).setOnClickListener(listener);
        findViewById(R.id.btn2).setOnClickListener(listener);
        findViewById(R.id.btn3).setOnClickListener(listener);
        findViewById(R.id.btn4).setOnClickListener(listener);
        findViewById(R.id.btn5).setOnClickListener(listener);
        findViewById(R.id.btn6).setOnClickListener(listener);
        findViewById(R.id.btn7).setOnClickListener(listener);
        findViewById(R.id.btn8).setOnClickListener(listener);
        findViewById(R.id.btn9).setOnClickListener(listener);
    }

    private void setOperatorOnClickListener() {
        View.OnClickListener listener = v -> {
            MaterialButton button = (MaterialButton) v;
            if (!currentInput.isEmpty()) {
                calculate();
                operator = button.getText().toString();
                if (Double.isNaN(firstValue)) {
                    firstValue = Double.parseDouble(currentInput);
                }
                tvFormula.setText(getString(R.string.formula_format, decimalFormat.format(firstValue), operator));
                currentInput = "";
            } else if (!Double.isNaN(firstValue)) {
                operator = button.getText().toString();
                tvFormula.setText(getString(R.string.formula_format, decimalFormat.format(firstValue), operator));
            }
        };

        findViewById(R.id.btnAdd).setOnClickListener(listener);
        findViewById(R.id.btnSubtract).setOnClickListener(listener);
        findViewById(R.id.btnMultiply).setOnClickListener(listener);
        findViewById(R.id.btnDivide).setOnClickListener(listener);
    }

    private void setScientificOnClickListener() {
        View.OnClickListener listener = v -> {
            MaterialButton button = (MaterialButton) v;
            String function = button.getText().toString();
            if (!currentInput.isEmpty()) {
                double val = Double.parseDouble(currentInput);
                double result = 0;
                switch (function) {
                    case "sin":
                        result = Math.sin(Math.toRadians(val));
                        break;
                    case "cos":
                        result = Math.cos(Math.toRadians(val));
                        break;
                    case "tan":
                        result = Math.tan(Math.toRadians(val));
                        break;
                    case "sinh":
                        result = Math.sinh(val);
                        break;
                    case "cosh":
                        result = Math.cosh(val);
                        break;
                    case "tanh":
                        result = Math.tanh(val);
                        break;
                    case "log":
                        result = Math.log10(val);
                        break;
                    case "√":
                        result = Math.sqrt(val);
                        break;
                    case "x²":
                        result = Math.pow(val, 2);
                        break;
                    case "π":
                        result = val * Math.PI;
                        break;
                }
                tvFormula.setText(getString(R.string.scientific_template, function, decimalFormat.format(val)));
                currentInput = decimalFormat.format(result);
                tvResult.setText(currentInput);
            }
        };

        findViewById(R.id.btnSin).setOnClickListener(listener);
        findViewById(R.id.btnCos).setOnClickListener(listener);
        findViewById(R.id.btnTan).setOnClickListener(listener);
        findViewById(R.id.btnSinh).setOnClickListener(listener);
        findViewById(R.id.btnCosh).setOnClickListener(listener);
        findViewById(R.id.btnTanh).setOnClickListener(listener);
        findViewById(R.id.btnLog).setOnClickListener(listener);
        findViewById(R.id.btnSqrt).setOnClickListener(listener);
        findViewById(R.id.btnSquare).setOnClickListener(listener);

        View.OnClickListener bracketListener = v -> {
            MaterialButton button = (MaterialButton) v;
            currentInput += button.getText().toString();
            tvResult.setText(currentInput);
        };
        findViewById(R.id.btnBracketOpen).setOnClickListener(bracketListener);
        findViewById(R.id.btnBracketClose).setOnClickListener(bracketListener);
    }

    private void calculate() {
        if (!Double.isNaN(firstValue) && !currentInput.isEmpty()) {
            secondValue = Double.parseDouble(currentInput);
            tvFormula.setText(getString(R.string.formula_complete_format, decimalFormat.format(firstValue), operator, decimalFormat.format(secondValue)));

            switch (operator) {
                case "+":
                    firstValue += secondValue;
                    break;
                case "-":
                    firstValue -= secondValue;
                    break;
                case "×":
                    firstValue *= secondValue;
                    break;
                case "÷":
                    if (secondValue != 0) {
                        firstValue /= secondValue;
                    } else {
                        tvResult.setText("Error");
                        firstValue = Double.NaN;
                        return;
                    }
                    break;
            }
            tvResult.setText(decimalFormat.format(firstValue));
        } else if (!currentInput.isEmpty()) {
            firstValue = Double.parseDouble(currentInput);
        }
    }
}