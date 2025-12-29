package com.example.s70446_question1;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtBill;
    RadioGroup radioGroupTip;
    Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        edtBill = findViewById(R.id.edtBill);
        radioGroupTip = findViewById(R.id.rgrpTip);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String billAmountStr = edtBill.getText().toString();
                if (billAmountStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter bill amount!! " + billAmountStr, Toast.LENGTH_SHORT).show();
                    return;
                }
                double billAmount = Double.parseDouble(billAmountStr);
                if (billAmount <= 0) {
                    Toast.makeText(MainActivity.this, "Invalid bill amount!! Bill amount must be greater than 0", Toast.LENGTH_SHORT).show();
                    return;
                }
                int selectedTipId = radioGroupTip.getCheckedRadioButtonId();
                if (selectedTipId == -1) {
                    Toast.makeText(MainActivity.this, "Please select a tip percentage", Toast.LENGTH_SHORT).show();
                    return;
                }
                double tipPercent = 0;
                if (selectedTipId == R.id.rbtn5) {
                    tipPercent = 0.05;
                } else if (selectedTipId == R.id.rbtn10) {
                    tipPercent = 0.10;
                } else if (selectedTipId == R.id.rbtn15) {
                    tipPercent = 0.15;
                }
                double tipAmount = billAmount * (tipPercent / 100);
                Toast.makeText(MainActivity.this, String.format("Tip Amount (RM): RM%.2f" , tipAmount), Toast.LENGTH_LONG).show();
            }
        });
    }
}