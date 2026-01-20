package com.example.unitconverter;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity{
    /*
    Attributes ->
                Button for the UNITS
                EditText field1
                TextView outfield1
     */
    private Button meterToKm, meterToCm,kiloToM;
    private EditText inputField1;
    private TextView outputField1;



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        /*
        Saved instances above
        Button
        EditText
        TextView
         */
        inputField1 = findViewById(R.id.inputNum);
        outputField1 = findViewById(R.id.textView);

        meterToKm = findViewById(R.id.meterToKm);
        meterToCm = findViewById(R.id.meterToCm);
        kiloToM = findViewById(R.id.kiloToM);

        /*
        Lambda's for the listener
         */
        meterToKm.setOnClickListener(v -> unitCalculator("meterToKm"));
        meterToCm.setOnClickListener(v -> unitCalculator("meterToCm"));
        kiloToM.setOnClickListener(v -> unitCalculator("kiloToM"));
    }

    // Method for the functions
    public void unitCalculator(String unitOperation) {
        String inputFieldNum1 = inputField1.getText().toString().trim();

        if (inputFieldNum1.isEmpty()) {
            Toast.makeText(this, "Field Can't be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        double unitInputToConvert;
        try {
            unitInputToConvert = Double.parseDouble(inputFieldNum1);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Exception has occur", Toast.LENGTH_SHORT).show();
            return;
        }


        double result = 0;

        switch (unitOperation) {
            case "meterToKm":
                    result = unitInputToConvert / 1000;
                break;
            case "meterToCm":
                    result = unitInputToConvert * 100;
                break;
            case "kiloToM":
                    result = unitInputToConvert * 1000;
                break;
            default:
                Toast.makeText(this, "Invalid", Toast.LENGTH_SHORT).show();
        }
        outputField1.setText(String.valueOf(result));
        Log.d("Success", "Calculated Value: " + result);
    }

}