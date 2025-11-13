package com.pdf.expert.reader.viewer.up;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText inputSteps;
    private AppCompatButton btnCalculateWalk, btnCopyWalkCalc, btnShareWalkCalc, btnResetWalkCalc;
    private CardView resultCardWalkCalc;
    private TextView textWalkCalcResult;
    private String walkCalcResultText = "";

    // Average values used for estimation:
    // 1 step ≈ 0.762 meters (0.000762 km)
    // 1 step ≈ 0.04 calories (for moderate pace & avg person)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputSteps = findViewById(R.id.inputSteps);
        btnCalculateWalk = findViewById(R.id.btnCalculateWalk);
        btnCopyWalkCalc = findViewById(R.id.btnCopyWalkCalc);
        btnShareWalkCalc = findViewById(R.id.btnShareWalkCalc);
        btnResetWalkCalc = findViewById(R.id.btnResetWalkCalc);
        resultCardWalkCalc = findViewById(R.id.resultCardWalkCalc);
        textWalkCalcResult = findViewById(R.id.textWalkCalcResult);

        btnCalculateWalk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateWalkEstimates();
            }
        });

        btnCopyWalkCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyWalkCalcResult();
            }
        });

        btnShareWalkCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareWalkCalcResult();
            }
        });

        btnResetWalkCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });
    }

    private void calculateWalkEstimates() {
        String stepsStr = inputSteps.getText().toString().trim();

        if (TextUtils.isEmpty(stepsStr)) {
            Toast.makeText(this, "Please enter number of steps.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int steps = Integer.parseInt(stepsStr);
            if (steps <= 0) {
                Toast.makeText(this, "Steps must be a positive number.", Toast.LENGTH_SHORT).show();
                return;
            }
            double distanceKm = steps * 0.000762; // meters to km
            double distanceMiles = distanceKm * 0.621371;
            double calories = steps * 0.04;

            walkCalcResultText = String.format(
                    "Distance: %.2f km (%.2f mi)\nCalories: %.0f kcal",
                    distanceKm, distanceMiles, calories);

            textWalkCalcResult.setText(walkCalcResultText);
            resultCardWalkCalc.setVisibility(View.VISIBLE);
            btnCopyWalkCalc.setVisibility(View.VISIBLE);
            btnShareWalkCalc.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid value entered.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyWalkCalcResult() {
        if (!TextUtils.isEmpty(walkCalcResultText)) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("WalkCalc Result", walkCalcResultText);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Result copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareWalkCalcResult() {
        if (!TextUtils.isEmpty(walkCalcResultText)) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, walkCalcResultText);
            startActivity(Intent.createChooser(shareIntent, "Share Walk Details"));
        }
    }

    private void resetAll() {
        inputSteps.setText("");
        resultCardWalkCalc.setVisibility(View.GONE);
        btnCopyWalkCalc.setVisibility(View.GONE);
        btnShareWalkCalc.setVisibility(View.GONE);
        walkCalcResultText = "";
    }
}