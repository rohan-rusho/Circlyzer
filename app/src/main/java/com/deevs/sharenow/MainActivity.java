package com.deevs.sharenow;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private AppCompatEditText inputRadius;
    private AppCompatButton btnCalculate, btnShare, btnCopy;
    private TextView textResultPlaceholder, textArea, textCircumference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputRadius = findViewById(R.id.inputRadius);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);
        textResultPlaceholder = findViewById(R.id.textResultPlaceholder);
        textArea = findViewById(R.id.textArea);
        textCircumference = findViewById(R.id.textCircumference);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCircle();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });
    }

    private void calculateCircle() {
        String radiusStr = inputRadius.getText().toString().trim();
        if (TextUtils.isEmpty(radiusStr)) {
            textArea.setText("");
            textCircumference.setText("");
            textResultPlaceholder.setText("Please enter radius");
            btnShare.setVisibility(View.GONE);
            btnCopy.setVisibility(View.GONE);
            return;
        }
        try {
            double radius = Double.parseDouble(radiusStr);
            if (radius < 0) {
                textArea.setText("");
                textCircumference.setText("");
                textResultPlaceholder.setText("Value must be positive");
                btnShare.setVisibility(View.GONE);
                btnCopy.setVisibility(View.GONE);
                return;
            }
            double area = Math.PI * radius * radius;
            double circumference = 2 * Math.PI * radius;
            String areaText = String.format("Area = π × %.2f² = %.5f", radius, area);
            String circumferenceText = String.format("Circumference = 2 × π × %.2f = %.5f", radius, circumference);
            textArea.setText(areaText);
            textCircumference.setText(circumferenceText);
            textResultPlaceholder.setText("Result:");
            btnShare.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            textArea.setText("");
            textCircumference.setText("");
            textResultPlaceholder.setText("Invalid number");
            btnShare.setVisibility(View.GONE);
            btnCopy.setVisibility(View.GONE);
        }
    }

    private void shareResult() {
        String areaResult = textArea.getText().toString();
        String circumferenceResult = textCircumference.getText().toString();
        if (!TextUtils.isEmpty(areaResult) && !TextUtils.isEmpty(circumferenceResult)) {
            String result = areaResult + "\n" + circumferenceResult;
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, result);
            startActivity(Intent.createChooser(shareIntent, "Share Result"));
        }
    }

    private void copyResult() {
        String areaResult = textArea.getText().toString();
        String circumferenceResult = textCircumference.getText().toString();
        if (!TextUtils.isEmpty(areaResult) && !TextUtils.isEmpty(circumferenceResult)) {
            String result = areaResult + "\n" + circumferenceResult;
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Circle Calculation", result);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Result copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }
}