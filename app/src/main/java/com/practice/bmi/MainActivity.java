package com.practice.bmi;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(android.os.Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText editWeight, editHeightft, editHeightinch;
        Button calculateBMI;
        TextView txView;
        LinearLayout linearMain;
        editWeight = findViewById(R.id.editWeight);
        editHeightft = findViewById(R.id.editHeightft);
        editHeightinch = findViewById(R.id.editHeightinch);
        calculateBMI = findViewById(R.id.calculateBMI);
        txView = findViewById(R.id.result);
        linearMain= findViewById(R.id.llMain);
        calculateBMI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int weight = Integer.parseInt(editWeight.getText().toString());
                int heightFt = Integer.parseInt(editHeightft.getText().toString());
                int heightInch = Integer.parseInt(editHeightinch.getText().toString());
                int totalInch = (heightFt * 12) + heightInch;
                double  totalCm = totalInch * 2.53;
                double totalM = totalCm / 100;
                double bmi = weight / (totalM * totalM);
                if (bmi > 25) {
                    txView.setText("You are OverWeight with BMI: " + bmi);
                    linearMain.setBackgroundColor(getResources().getColor(R.color.red_overweight));
                } else if (bmi < 18) {
                    txView.setText("You are UnderWeight with BMI: " + bmi);
                    linearMain.setBackgroundColor(getResources().getColor(R.color.purple_200));
                } else {
                    txView.setText("You are Healthy with BMI: " + bmi);
                    linearMain.setBackgroundColor(getResources().getColor(R.color.teal_200));
                }
            }
        });
    }
}

