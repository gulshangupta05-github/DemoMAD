package com.gulshan.demoandroid.SAF;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import android.view.View;
import java.math.BigDecimal;
import java.math.RoundingMode;
import com.gulshan.demoandroid.R;

public class CaculatorActivity extends AppCompatActivity {

    private TextView tvDisplay, tvHistory;
    private String input = "" ; // Currently Type number
    private String operator = "";// + - % /
    private double firstNumber = 0; //First Number
    private boolean justCalculated = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_caculator);

        tvDisplay = findViewById(R.id.tvDisplay);
        tvHistory = findViewById(R.id.tvHistory);
        // Number Buttons (0-9)
        int[] numberIds = {R.id.btn0,R.id.btn1,R.id.btn2,R.id.btn3,R.id.btn4,R.id.btn5,
                            R.id.btn6,R.id.btn7 ,R.id.btn8,R.id.btn9};

            for (int id : numberIds){
                findViewById(id).setOnClickListener(v ->
                        onNumberClick(((TextView)v).getText().toString()));
            }

            int[] operatorIds = { R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv};
        for (int id : operatorIds) {
            findViewById(id).setOnClickListener(v ->
                    onOperatorClick(((TextView) v).getText().toString()));
        }
        findViewById(R.id.btnDot).setOnClickListener(v -> onDotClick());
        findViewById(R.id.btnEq).setOnClickListener(v -> onEqualsClick());
        findViewById(R.id.btnClear).setOnClickListener(v -> clearAll());
        findViewById(R.id.btnDel).setOnClickListener(v -> onDeleteClick());
    }


    private void onNumberClick(String digit) {
        if(justCalculated){
            input = "";
            tvHistory.setText("");
            justCalculated= false;
        }
        if (input.equals(0)){
            input= digit;
        }else {
            input+= digit;
        }
        updateDisplay();

    }
    private void onOperatorClick(String op) {
        if (input.isEmpty()) {
            if (!operator.isEmpty()) {
                operator = op;
                tvHistory.setText(format(firstNumber) + " " + operator);
            }
            return;
        }

        double current = Double.parseDouble(input);

        if (!operator.isEmpty()) {
            double result = calculate(firstNumber, current, operator);
            if (Double.isNaN(result)) {
                showError();
                return;
            }
            firstNumber = result;
        } else {
            firstNumber = current;
        }

        operator = op;
        input = "";
        justCalculated = false;
        tvHistory.setText(format(firstNumber) + " " + operator);
        tvDisplay.setText(format(firstNumber));
    }

    private void onDotClick() {
        if (justCalculated) {
            input = "";
            tvHistory.setText("");
            justCalculated = false;
        }
        if (input.contains(".")) return;
        if (input.isEmpty()) input = "0";
        input += ".";
        updateDisplay();
    }
    private void onEqualsClick() {
        if (operator.isEmpty() || input.isEmpty()) return;

        double second = Double.parseDouble(input);
        double result = calculate(firstNumber, second, operator);

        if (Double.isNaN(result)) {
            showError();
            return;
        }

        tvHistory.setText(format(firstNumber) + " " + operator + " " + format(second) + " =");
        input = format(result);
        operator = "";
        justCalculated = true;
        updateDisplay();
    }
    private void clearAll() {
        input = "";
        operator = "";
        firstNumber = 0;
        justCalculated = false;
        tvHistory.setText("");
        tvDisplay.setText("0");
    }
    private void showError() {
        clearAll();
        tvDisplay.setText("Error");
        tvHistory.setText("Cannot divide by 0");
    }
    private void onDeleteClick() {
        if (justCalculated || input.isEmpty()) return;
        input = input.substring(0, input.length() - 1);
        updateDisplay();
    }
    private double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "×": return a * b;
            case "÷":
                if (b == 0) return Double.NaN;   // divide by zero
                return a / b;
        }
        return 0;
    }
    private void updateDisplay() {
        tvDisplay.setText(input.isEmpty() ? "0" : input);
    }
    private String format(double value) {
        return new BigDecimal(value)
                .setScale(8, RoundingMode.HALF_UP)
                .stripTrailingZeros()
                .toPlainString();
    }

}