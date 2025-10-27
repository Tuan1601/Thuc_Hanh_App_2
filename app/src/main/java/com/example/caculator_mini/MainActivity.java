package com.example.caculator_mini;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    TextView tvExpression;
    RecyclerView recyclerHistory;
    CalculationAdapter adapter;
    List<Calculation> historyList = new ArrayList<>();

    String currentInput = "";
    String operator = "";
    double firstNum = 0;
    boolean isOperatorClicked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvExpression = findViewById(R.id.tvExpression);
        recyclerHistory = findViewById(R.id.recyclerHistory);

        adapter = new CalculationAdapter(historyList);
        recyclerHistory.setLayoutManager(new LinearLayoutManager(this));
        recyclerHistory.setAdapter(adapter);

        // Xử lý số
        int[] numberIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};

        for (int id : numberIds) {
            Button btn = findViewById(id);
            btn.setOnClickListener(v -> {
                currentInput += btn.getText().toString();
                tvExpression.setText(currentInput);
            });
        }

        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (!currentInput.contains(".")) {
                currentInput += ".";
                tvExpression.setText(currentInput);
            }
        });

        // Phép toán
        findViewById(R.id.btnAdd).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> setOperator("/"));

        findViewById(R.id.btnEqual).setOnClickListener(v -> calculateResult());
        findViewById(R.id.btnClear).setOnClickListener(v -> clearAll());
    }

    private void setOperator(String op) {
        if (currentInput.isEmpty()) return;
        firstNum = Double.parseDouble(currentInput);
        operator = op;
        currentInput = "";
        isOperatorClicked = true;
    }

    private void calculateResult() {
        if (operator.isEmpty() || currentInput.isEmpty()) return;

        double secondNum = Double.parseDouble(currentInput);
        double result = 0;

        switch (operator) {
            case "+":
                result = firstNum + secondNum;
                break;
            case "-":
                result = firstNum - secondNum;
                break;
            case "*":
                result = firstNum * secondNum;
                break;
            case "/":
                if (secondNum == 0) {
                    Toast.makeText(this, "Không thể chia cho 0!", Toast.LENGTH_SHORT).show();
                    return;
                }
                result = firstNum / secondNum;
                break;
        }

        String expression = firstNum + " " + operator + " " + secondNum + " = " + result;
        tvExpression.setText(String.valueOf(result));

        // Lưu lịch sử
        historyList.add(0, new Calculation(expression));
        adapter.notifyItemInserted(0);
        recyclerHistory.scrollToPosition(0);

        // Reset
        firstNum = result;
        currentInput = "";
        operator = "";
        isOperatorClicked = false;
    }

    private void clearAll() {
        currentInput = "";
        operator = "";
        firstNum = 0;
        tvExpression.setText("0");
    }
}
