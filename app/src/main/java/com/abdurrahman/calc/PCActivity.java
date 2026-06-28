package com.abdurrahman.calc;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.math.BigInteger;
import java.util.Locale;

public class PCActivity extends AppCompatActivity {

    private EditText etN, etR;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pc);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("P & C");
        }

        etN = findViewById(R.id.etN);
        etR = findViewById(R.id.etR);
        tvResult = findViewById(R.id.tvResult);

        findViewById(R.id.btnNpr).setOnClickListener(v -> calculate(true, false));
        findViewById(R.id.btnNcr).setOnClickListener(v -> calculate(false, false));
        findViewById(R.id.btnFactorial).setOnClickListener(v -> calculate(false, true));
    }

    private void calculate(boolean isPermutation, boolean isFactorial) {
        try {
            String nStr = etN.getText().toString();
            if (nStr.isEmpty()) {
                Toast.makeText(this, "Please enter n", Toast.LENGTH_SHORT).show();
                return;
            }
            int n = Integer.parseInt(nStr);

            if (isFactorial) {
                if (n < 0) {
                    Toast.makeText(this, "n must be non-negative", Toast.LENGTH_SHORT).show();
                    return;
                }
                tvResult.setText(String.format(Locale.getDefault(), "%d! = %s", n, factorial(n).toString()));
                return;
            }

            String rStr = etR.getText().toString();
            if (rStr.isEmpty()) {
                Toast.makeText(this, "Please enter r", Toast.LENGTH_SHORT).show();
                return;
            }
            int r = Integer.parseInt(rStr);

            if (n < 0 || r < 0 || r > n) {
                Toast.makeText(this, "Invalid input: ensure n >= r >= 0", Toast.LENGTH_SHORT).show();
                return;
            }

            if (isPermutation) {
                BigInteger res = factorial(n).divide(factorial(n - r));
                tvResult.setText(String.format(Locale.getDefault(), "%dP%d = %s", n, r, res.toString()));
            } else {
                BigInteger res = factorial(n).divide(factorial(r).multiply(factorial(n - r)));
                tvResult.setText(String.format(Locale.getDefault(), "%dC%d = %s", n, r, res.toString()));
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show();
        }
    }

    private BigInteger factorial(int num) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= num; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
