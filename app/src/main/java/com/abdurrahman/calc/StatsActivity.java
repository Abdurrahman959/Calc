package com.abdurrahman.calc;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class StatsActivity extends AppCompatActivity {

    private EditText etData;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Statistics");
        }

        etData = findViewById(R.id.etData);
        tvResult = findViewById(R.id.tvResult);

        findViewById(R.id.btnMean).setOnClickListener(v -> calculate(Operation.MEAN));
        findViewById(R.id.btnMedian).setOnClickListener(v -> calculate(Operation.MEDIAN));
        findViewById(R.id.btnMode).setOnClickListener(v -> calculate(Operation.MODE));
        findViewById(R.id.btnRange).setOnClickListener(v -> calculate(Operation.RANGE));
        findViewById(R.id.btnVariance).setOnClickListener(v -> calculate(Operation.VARIANCE));
        findViewById(R.id.btnStdDev).setOnClickListener(v -> calculate(Operation.STD_DEV));
    }

    private enum Operation {
        MEAN, MEDIAN, MODE, RANGE, VARIANCE, STD_DEV
    }

    private void calculate(Operation op) {
        String input = etData.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter data", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            String[] parts = input.split("[,\\s]+");
            List<Double> data = new ArrayList<>();
            for (String p : parts) {
                if (!p.trim().isEmpty()) {
                    data.add(Double.parseDouble(p.trim()));
                }
            }

            if (data.isEmpty()) return;

            String resultText = "";
            switch (op) {
                case MEAN:
                    resultText = String.format(Locale.getDefault(), "Mean: %.4f", calculateMean(data));
                    break;
                case MEDIAN:
                    resultText = String.format(Locale.getDefault(), "Median: %.4f", calculateMedian(data));
                    break;
                case MODE:
                    resultText = "Mode: " + calculateMode(data);
                    break;
                case RANGE:
                    resultText = String.format(Locale.getDefault(), "Range: %.4f", calculateRange(data));
                    break;
                case VARIANCE:
                    double meanV = calculateMean(data);
                    resultText = String.format(Locale.getDefault(), "Variance: %.4f", calculateVariance(data, meanV));
                    break;
                case STD_DEV:
                    double meanS = calculateMean(data);
                    resultText = String.format(Locale.getDefault(), "Std Dev: %.4f", Math.sqrt(calculateVariance(data, meanS)));
                    break;
            }
            tvResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid data format", Toast.LENGTH_SHORT).show();
        }
    }

    private double calculateMean(List<Double> data) {
        double sum = 0;
        for (double d : data) sum += d;
        return sum / data.size();
    }

    private double calculateMedian(List<Double> data) {
        List<Double> sorted = new ArrayList<>(data);
        Collections.sort(sorted);
        int size = sorted.size();
        if (size % 2 == 0) {
            return (sorted.get(size / 2 - 1) + sorted.get(size / 2)) / 2.0;
        } else {
            return sorted.get(size / 2);
        }
    }

    private String calculateMode(List<Double> data) {
        Map<Double, Integer> counts = new HashMap<>();
        for (double d : data) {
            counts.put(d, counts.getOrDefault(d, 0) + 1);
        }
        int max = Collections.max(counts.values());
        if (max == 1 && data.size() > 1) return "No unique mode";
        
        List<Double> modes = new ArrayList<>();
        for (Map.Entry<Double, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == max) {
                modes.add(entry.getKey());
            }
        }
        return modes.toString();
    }

    private double calculateRange(List<Double> data) {
        return Collections.max(data) - Collections.min(data);
    }

    private double calculateVariance(List<Double> data, double mean) {
        double sumSq = 0;
        for (double d : data) {
            sumSq += Math.pow(d - mean, 2);
        }
        return sumSq / data.size();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
