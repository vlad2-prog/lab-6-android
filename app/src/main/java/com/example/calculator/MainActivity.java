package com.example.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private Button buttonAdd, buttonSubtract, buttonDivide, buttonMultiply, buttonPower, buttonClean;
    private Button buttonAbout; // Новая кнопка "О разработчике"
    private TextView operation, result;
    private EditText number1, number2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setClickListeners();
    }

    private void initializeViews() {
        buttonAdd = findViewById(R.id.buttonAdd);
        buttonSubtract = findViewById(R.id.buttonSubtract);
        buttonDivide = findViewById(R.id.buttonDivide);
        buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonPower = findViewById(R.id.buttonPower);
        buttonClean = findViewById(R.id.buttonClean);
        buttonAbout = findViewById(R.id.buttonAbout); // Новая кнопка

        operation = findViewById(R.id.operation);
        result = findViewById(R.id.result);
        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);
    }

    private void setClickListeners() {
        buttonAdd.setOnClickListener(this);
        buttonSubtract.setOnClickListener(this);
        buttonDivide.setOnClickListener(this);
        buttonMultiply.setOnClickListener(this);
        buttonPower.setOnClickListener(this);
        buttonClean.setOnClickListener(this);
        buttonAbout.setOnClickListener(this); // Добавляем слушатель для новой кнопки
    }

    @Override
    public void onClick(View v) {
        int viewId = v.getId();

        if (viewId == R.id.buttonAbout) {
            // Переход на экран "О разработчике"
            Intent intent = new Intent(MainActivity.this, AboutDeveloperActivity.class);
            startActivity(intent);
            return;
        }

        String num1Str = number1.getText().toString();
        String num2Str = number2.getText().toString();

        if (viewId == R.id.buttonAdd) {
            operation.setText("+");
            if (!num1Str.isEmpty() && !num2Str.isEmpty()) {
                calculateAndDisplay(num1Str, num2Str, '+');
            }
        } else if (viewId == R.id.buttonSubtract) {
            operation.setText("-");
            if (!num1Str.isEmpty() && !num2Str.isEmpty()) {
                calculateAndDisplay(num1Str, num2Str, '-');
            }
        } else if (viewId == R.id.buttonMultiply) {
            operation.setText("*");
            if (!num1Str.isEmpty() && !num2Str.isEmpty()) {
                calculateAndDisplay(num1Str, num2Str, '*');
            }
        } else if (viewId == R.id.buttonDivide) {
            operation.setText("/");
            if (!num1Str.isEmpty() && !num2Str.isEmpty()) {
                calculateAndDisplay(num1Str, num2Str, '/');
            }
        } else if (viewId == R.id.buttonPower) {
            operation.setText("^");
            if (!num1Str.isEmpty() && !num2Str.isEmpty()) {
                calculateAndDisplay(num1Str, num2Str, '^');
            }
        } else if (viewId == R.id.buttonClean) {
            // Очищаем все поля
            number1.setText("");
            operation.setText("");
            number2.setText("");
            result.setText("");
        }
    }

    private void calculateAndDisplay(String num1Str, String num2Str, char operator) {
        try {
            double num1 = Double.parseDouble(num1Str);
            double num2 = Double.parseDouble(num2Str);
            double res = 0;

            switch (operator) {
                case '+':
                    res = num1 + num2;
                    break;
                case '-':
                    res = num1 - num2;
                    break;
                case '*':
                    res = num1 * num2;
                    break;
                case '/':
                    if (num2 != 0) {
                        res = num1 / num2;
                    } else {
                        result.setText("Error");
                        return;
                    }
                    break;
                case '^':
                    res = Math.pow(num1, num2);
                    break;
            }

            // Форматируем результат
            if (res == (long) res) {
                result.setText(String.format("%d", (long) res));
            } else {
                result.setText(String.format("%.6f", res).replaceAll("0*$", "").replaceAll("\\.$", ""));
            }

        } catch (NumberFormatException e) {
            result.setText("Error");
        } catch (Exception e) {
            result.setText("Error");
        }
    }
}