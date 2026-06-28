package com.abdurrahman.calc;

import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MatrixActivity extends AppCompatActivity {

    private GridLayout gridA, gridB;
    private TextView tvResult;
    private int currentSize = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_matrix);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Matrix Lab");
        }

        gridA = findViewById(R.id.gridMatrixA);
        gridB = findViewById(R.id.gridMatrixB);
        tvResult = findViewById(R.id.tvMatrixResult);

        setupGrid(2);

        findViewById(R.id.btnSize2).setOnClickListener(v -> setupGrid(2));
        findViewById(R.id.btnSize3).setOnClickListener(v -> setupGrid(3));
        findViewById(R.id.btnSize4).setOnClickListener(v -> setupGrid(4));

        findViewById(R.id.btnDet).setOnClickListener(v -> calculateDet());
        findViewById(R.id.btnTranspose).setOnClickListener(v -> calculateTranspose());
        findViewById(R.id.btnInverse).setOnClickListener(v -> calculateInverse());
        findViewById(R.id.btnMatrixAdd).setOnClickListener(v -> calculateMatrixOp(1));
        findViewById(R.id.btnMatrixSub).setOnClickListener(v -> calculateMatrixOp(2));
        findViewById(R.id.btnMatrixMul).setOnClickListener(v -> calculateMatrixOp(3));
    }

    private void setupGrid(int size) {
        currentSize = size;
        gridA.removeAllViews();
        gridB.removeAllViews();
        gridA.setColumnCount(size);
        gridA.setRowCount(size);
        gridB.setColumnCount(size);
        gridB.setRowCount(size);

        for (int i = 0; i < size * size; i++) {
            gridA.addView(createMatrixEditText());
            gridB.addView(createMatrixEditText());
        }
    }

    private EditText createMatrixEditText() {
        EditText et = new EditText(this);
        et.setLayoutParams(new GridLayout.LayoutParams(
                GridLayout.spec(GridLayout.UNDEFINED, 1f),
                GridLayout.spec(GridLayout.UNDEFINED, 1f)
        ));
        et.setMinWidth(120);
        et.setGravity(Gravity.CENTER);
        et.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL | InputType.TYPE_NUMBER_FLAG_SIGNED);
        et.setTextColor(getResources().getColor(R.color.white));
        et.setBackgroundColor(getResources().getColor(R.color.btn_dark));
        et.setHint("0");
        et.setHintTextColor(getResources().getColor(R.color.text_gray));
        return et;
    }

    private double[][] getMatrix(GridLayout grid) {
        double[][] matrix = new double[currentSize][currentSize];
        for (int i = 0; i < currentSize; i++) {
            for (int j = 0; j < currentSize; j++) {
                EditText et = (EditText) grid.getChildAt(i * currentSize + j);
                String val = et.getText().toString();
                matrix[i][j] = val.isEmpty() ? 0 : Double.parseDouble(val);
            }
        }
        return matrix;
    }

    private void calculateDet() {
        try {
            double[][] a = getMatrix(gridA);
            double det = determinant(a);
            tvResult.setText(String.format(Locale.getDefault(), "Determinant of A: %.4f", det));
        } catch (Exception e) {
            Toast.makeText(this, "Error in input", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateTranspose() {
        try {
            double[][] a = getMatrix(gridA);
            double[][] t = transpose(a);
            tvResult.setText(getString(R.string.msg_transpose, matrixToString(t)));
        } catch (Exception e) {
            Toast.makeText(this, "Error in input", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateInverse() {
        try {
            double[][] a = getMatrix(gridA);
            double det = determinant(a);
            if (det == 0) {
                tvResult.setText(getString(R.string.msg_no_inverse));
                return;
            }
            double[][] inv = inverse(a);
            tvResult.setText(getString(R.string.msg_inverse, matrixToString(inv)));
        } catch (Exception e) {
            Toast.makeText(this, "Error in input", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateMatrixOp(int op) {
        try {
            double[][] a = getMatrix(gridA);
            double[][] b = getMatrix(gridB);
            double[][] res = new double[currentSize][currentSize];
            String label = "";
            switch (op) {
                case 1:
                    label = "A + B";
                    for (int i = 0; i < currentSize; i++)
                        for (int j = 0; j < currentSize; j++) res[i][j] = a[i][j] + b[i][j];
                    break;
                case 2:
                    label = "A - B";
                    for (int i = 0; i < currentSize; i++)
                        for (int j = 0; j < currentSize; j++) res[i][j] = a[i][j] - b[i][j];
                    break;
                case 3:
                    label = "A × B";
                    for (int i = 0; i < currentSize; i++) {
                        for (int j = 0; j < currentSize; j++) {
                            for (int k = 0; k < currentSize; k++) {
                                res[i][j] += a[i][k] * b[k][j];
                            }
                        }
                    }
                    break;
            }
            tvResult.setText(getString(R.string.msg_matrix_op, label, matrixToString(res)));
        } catch (Exception e) {
            Toast.makeText(this, "Error in input", Toast.LENGTH_SHORT).show();
        }
    }

    private double determinant(double[][] matrix) {
        int n = matrix.length;
        if (n == 1) return matrix[0][0];
        if (n == 2) return (matrix[0][0] * matrix[1][1]) - (matrix[0][1] * matrix[1][0]);
        double det = 0;
        for (int i = 0; i < n; i++) {
            double[][] sub = new double[n - 1][n - 1];
            for (int j = 1; j < n; j++) {
                int col = 0;
                for (int k = 0; k < n; k++) {
                    if (k == i) continue;
                    sub[j - 1][col++] = matrix[j][k];
                }
            }
            det += Math.pow(-1, i) * matrix[0][i] * determinant(sub);
        }
        return det;
    }

    private double[][] transpose(double[][] matrix) {
        double[][] res = new double[currentSize][currentSize];
        for (int i = 0; i < currentSize; i++)
            for (int j = 0; j < currentSize; j++) res[j][i] = matrix[i][j];
        return res;
    }

    private double[][] inverse(double[][] matrix) {
        int n = matrix.length;
        double[][] adj = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                double[][] sub = new double[n - 1][n - 1];
                int r = 0;
                for (int row = 0; row < n; row++) {
                    if (row == i) continue;
                    int c = 0;
                    for (int col = 0; col < n; col++) {
                        if (col == j) continue;
                        sub[r][c++] = matrix[row][col];
                    }
                    r++;
                }
                adj[j][i] = Math.pow(-1, i + j) * determinant(sub);
            }
        }
        double det = determinant(matrix);
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) adj[i][j] /= det;
        return adj;
    }

    private String matrixToString(double[][] matrix) {
        StringBuilder sb = new StringBuilder();
        for (double[] row : matrix) {
            for (double val : row) {
                sb.append(String.format(Locale.getDefault(), "%8.2f ", val));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
