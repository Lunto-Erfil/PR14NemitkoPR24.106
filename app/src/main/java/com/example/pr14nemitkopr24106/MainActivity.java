package com.example.pr14nemitkopr24106;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView tvDisplay;
    TextView tvResult;

    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
    Button btnAdd, btnSub, btnMult, btnDiv;
    Button btnDot, btnEquals, btnClear;

    String currentNumber = "0";
    String firstNumber = "";
    String oper = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);
        tvResult = findViewById(R.id.tvResult);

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

        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMult = findViewById(R.id.btnMult);
        btnDiv = findViewById(R.id.btnDiv);

        btnDot = findViewById(R.id.btnDot);
        btnEquals = findViewById(R.id.btnEquals);
        btnClear = findViewById(R.id.btnClear);

        btn0.setOnClickListener(this);
        btn1.setOnClickListener(this);
        btn2.setOnClickListener(this);
        btn3.setOnClickListener(this);
        btn4.setOnClickListener(this);
        btn5.setOnClickListener(this);
        btn6.setOnClickListener(this);
        btn7.setOnClickListener(this);
        btn8.setOnClickListener(this);
        btn9.setOnClickListener(this);

        btnAdd.setOnClickListener(this);
        btnSub.setOnClickListener(this);
        btnMult.setOnClickListener(this);
        btnDiv.setOnClickListener(this);

        btnDot.setOnClickListener(this);
        btnEquals.setOnClickListener(this);
        btnClear.setOnClickListener(this);
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btn0 || id == R.id.btn1 || id == R.id.btn2 || id == R.id.btn3 ||
                id == R.id.btn4 || id == R.id.btn5 || id == R.id.btn6 || id == R.id.btn7 ||
                id == R.id.btn8 || id == R.id.btn9) {
            Button btn = (Button) v;
            String digit = btn.getText().toString();

            if (currentNumber.equals("0")) {
                currentNumber = digit;
            } else {
                currentNumber += digit;
            }
            tvDisplay.setText(currentNumber);
            return;
        }

        if (id == R.id.btnDot) {
            if (!currentNumber.contains(".")) {
                currentNumber += ".";
                tvDisplay.setText(currentNumber);
            }
            return;
        }

        if (id == R.id.btnAdd || id == R.id.btnSub || id == R.id.btnMult || id == R.id.btnDiv) {
            if (!currentNumber.isEmpty() && !currentNumber.equals("0")) {
                if (!firstNumber.isEmpty() && !oper.isEmpty()) {
                    calculate();
                }
                firstNumber = currentNumber;
                currentNumber = "0";
            }

            if (id == R.id.btnAdd) {
                oper = "+";
            } else if (id == R.id.btnSub) {
                oper = "-";
            } else if (id == R.id.btnMult) {
                oper = "*";
            } else if (id == R.id.btnDiv) {
                oper = "/";
            }
            return;
        }

        if (id == R.id.btnEquals) {
            if (!firstNumber.isEmpty() && !oper.isEmpty() && !currentNumber.isEmpty()) {
                calculate();
            }
            return;
        }

        if (id == R.id.btnClear) {
            currentNumber = "0";
            firstNumber = "";
            oper = "";
            tvDisplay.setText("0");
            tvResult.setText("");
        }
    }

    @SuppressLint("SetTextI18n")
    private void calculate() {
        if (firstNumber.isEmpty() || oper.isEmpty() || currentNumber.isEmpty()) {
            return;
        }

        float num1 = Float.parseFloat(firstNumber);
        float num2 = Float.parseFloat(currentNumber);
        float result = 0;

        switch (oper) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    tvResult.setText(getString(R.string.div_by_zero));
                    currentNumber = "0";
                    firstNumber = "";
                    oper = "";
                    tvDisplay.setText("0");
                    return;
                }
                result = num1 / num2;
                break;
        }

        tvResult.setText(firstNumber + " " + oper + " " + num2 + " = " + result);

        currentNumber = String.valueOf(result);

        if (currentNumber.endsWith(".0")) {
            currentNumber = currentNumber.substring(0, currentNumber.length() - 2);
        }
        tvDisplay.setText(currentNumber);

        firstNumber = "";
        oper = "";
    }
}
