package com.example.mycalculator;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity implements View.OnClickListener {
    private TextView tvDisplay;
    private String currentNumber = "";
    private String operator = "";
    private double firstNumber = 0;
    private boolean isNewOperation = true;
    private boolean hasDecimal = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize display
        tvDisplay = findViewById(R.id.tvDisplay);

        // Initialize number buttons
        findViewById(R.id.btn0).setOnClickListener(this);
        findViewById(R.id.btn1).setOnClickListener(this);
        findViewById(R.id.btn2).setOnClickListener(this);
        findViewById(R.id.btn3).setOnClickListener(this);
        findViewById(R.id.btn4).setOnClickListener(this);
        findViewById(R.id.btn5).setOnClickListener(this);
        findViewById(R.id.btn6).setOnClickListener(this);
        findViewById(R.id.btn7).setOnClickListener(this);
        findViewById(R.id.btn8).setOnClickListener(this);
        findViewById(R.id.btn9).setOnClickListener(this);

        // Initialize operator buttons
        findViewById(R.id.btnAdd).setOnClickListener(this);
        findViewById(R.id.btnSubtract).setOnClickListener(this);
        findViewById(R.id.btnMultiply).setOnClickListener(this);
        findViewById(R.id.btnDivide).setOnClickListener(this);
        findViewById(R.id.btnEquals).setOnClickListener(this);

        // Initialize function buttons
        findViewById(R.id.btnClear).setOnClickListener(this);
        findViewById(R.id.btnDecimal).setOnClickListener(this);
        findViewById(R.id.btnPercent).setOnClickListener(this);
        findViewById(R.id.btnPlusMinus).setOnClickListener(this);
    }
    @Override
    public void onClick(View view) {
        Button button = (Button) view;
        String buttonText = button.getText().toString();

        int viewId = view.getId();

        // Number buttons
        if (viewId == R.id.btn0 || viewId == R.id.btn1 || viewId == R.id.btn2 ||
                viewId == R.id.btn3 || viewId == R.id.btn4 || viewId == R.id.btn5 ||
                viewId == R.id.btn6 || viewId == R.id.btn7 || viewId == R.id.btn8 ||
                viewId == R.id.btn9) {
            handleNumber(buttonText);
        }
        // Operator buttons
        else if (viewId == R.id.btnAdd || viewId == R.id.btnSubtract ||
                viewId == R.id.btnMultiply || viewId == R.id.btnDivide) {
            handleOperator(buttonText);
        }
        // Equals button
        else if (viewId == R.id.btnEquals) {
            calculateResult();
        }
        // Clear button
        else if (viewId == R.id.btnClear) {
            clearAll();
        }
        // Decimal button
        else if (viewId == R.id.btnDecimal) {
            handleDecimal();
        }
        // Percent button
        else if (viewId == R.id.btnPercent) {
            handlePercent();
        }
        // Plus/Minus button
        else if (viewId == R.id.btnPlusMinus) {
            handlePlusMinus();
        }
    }

    private void handleNumber(String number) {
        if (isNewOperation) {
            currentNumber = number;
            isNewOperation = false;
        } else {
            if (currentNumber.equals("0") && !number.equals("0")) {
                currentNumber = number;
            } else {
                currentNumber += number;
            }
        }
        updateDisplay(currentNumber);
    }

    private void handleOperator(String op) {
        if (!operator.isEmpty() && !isNewOperation) {
            calculateResult();
        }

        firstNumber = Double.parseDouble(currentNumber);
        operator = op;
        isNewOperation = true;
        hasDecimal = false;
    }

    private void calculateResult() {
        if (operator.isEmpty() || isNewOperation) {
            return;
        }

        double secondNumber = Double.parseDouble(currentNumber);
        double result = 0;

        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "×":
                result = firstNumber * secondNumber;
                break;
            case "÷":
                if (secondNumber != 0) {
                    result = firstNumber / secondNumber;
                } else {
                    updateDisplay("Error");
                    clearAll();
                    return;
                }
                break;
        }

        currentNumber = formatResult(result);
        updateDisplay(currentNumber);
        operator = "";
        isNewOperation = true;
        hasDecimal = currentNumber.contains(".");
    }

    private void handleDecimal() {
        if (isNewOperation) {
            currentNumber = "0.";
            isNewOperation = false;
            hasDecimal = true;
        } else if (!hasDecimal) {
            currentNumber += ".";
            hasDecimal = true;
        }
        updateDisplay(currentNumber);
    }

    private void handlePercent() {
        if (!currentNumber.isEmpty()) {
            double value = Double.parseDouble(currentNumber) / 100;
            currentNumber = formatResult(value);
            updateDisplay(currentNumber);
            hasDecimal = currentNumber.contains(".");
        }
    }

    private void handlePlusMinus() {
        if (!currentNumber.isEmpty() && !currentNumber.equals("0")) {
            if (currentNumber.startsWith("-")) {
                currentNumber = currentNumber.substring(1);
            } else {
                currentNumber = "-" + currentNumber;
            }
            updateDisplay(currentNumber);
        }
    }

    private void clearAll() {
        currentNumber = "";
        operator = "";
        firstNumber = 0;
        isNewOperation = true;
        hasDecimal = false;
        updateDisplay("0");
    }

    private void updateDisplay(String value) {
        tvDisplay.setText(value);
    }

    private String formatResult(double result) {
        if (result == (long) result) {
            return String.valueOf((long) result);
        } else {
            return String.valueOf(result);
        }
    }
}