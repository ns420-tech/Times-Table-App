package com.example.timestableapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText numberInput;
    Button btnShowTable;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        numberInput = findViewById(R.id.numberInput);
        btnShowTable = findViewById(R.id.btnShowTable);
        resultText = findViewById(R.id.resultText);

        btnShowTable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String input = numberInput.getText().toString();

                if (!input.isEmpty()) {
                    int number = Integer.parseInt(input);
                    String result = "";

                    for (int i = 1; i <= 10; i++) {
                        result += number + " x " + i + " = " + (number * i) + "\n";
                    }

                    resultText.setText(result);
                } else {
                    resultText.setText("Please enter a number");
                }
            }
        });
    }
}
