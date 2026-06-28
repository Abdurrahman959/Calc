package com.abdurrahman.calc;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class AdvancedActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_advanced);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        findViewById(R.id.cardMatrix).setOnClickListener(v -> {
            startActivity(new Intent(this, MatrixActivity.class));
        });

        findViewById(R.id.cardStats).setOnClickListener(v -> {
            startActivity(new Intent(this, StatsActivity.class));
        });

        findViewById(R.id.cardPC).setOnClickListener(v -> {
            startActivity(new Intent(this, PCActivity.class));
        });
    }
}