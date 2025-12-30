package com.my.profile.seller;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editNumber, editExponent;
    private TextView textResult;
    private AppCompatButton btnCopy, btnShare;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editNumber = findViewById(R.id.editNumber);
        editExponent = findViewById(R.id.editExponent);
        textResult = findViewById(R.id.textPowerResult);
        btnCopy = findViewById(R.id.btnCopyPower);
        btnShare = findViewById(R.id.btnSharePower);

        findViewById(R.id.btnCalculatePower).setOnClickListener(v -> calculatePower());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        findViewById(R.id.btnResetPower).setOnClickListener(v -> reset());
    }

    private void calculatePower() {
        String numStr = editNumber.getText().toString().trim();
        String expStr = editExponent.getText().toString().trim();

        if (numStr.isEmpty() || expStr.isEmpty()) {
            Toast.makeText(this, "Enter all values", Toast.LENGTH_SHORT).show();
            return;
        }

        double number = Double.parseDouble(numStr);
        double exponent = Double.parseDouble(expStr);

        double powerValue = Math.pow(number, exponent);
        double squareValue = number * number;
        double growthFactor = powerValue / number;

        DecimalFormat df = new DecimalFormat("#.####");

        resultText =
                "Power value: " + df.format(powerValue) + "\n" +
                        "Square comparison: " + df.format(squareValue) + "\n" +
                        "Growth factor: " + df.format(growthFactor);

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(
                ClipData.newPlainText("PowerCompare", resultText));
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(intent, "Share Result"));
    }

    private void reset() {
        editNumber.setText("");
        editExponent.setText("");
        textResult.setText("Power result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
        resultText = "";
    }
}
