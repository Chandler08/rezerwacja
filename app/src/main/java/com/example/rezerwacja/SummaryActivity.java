package com.example.rezerwacja;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        TextView textSummary = findViewById(R.id.textSummary);
        Button btnConfirm = findViewById(R.id.btnConfirm);
        Button btnCancel = findViewById(R.id.btnCancel);

        String name = getIntent().getStringExtra(MainActivity.EXTRA_NAME);
        String date = getIntent().getStringExtra(MainActivity.EXTRA_DATE);
        boolean isVip = getIntent().getBooleanExtra(MainActivity.EXTRA_VIP, false);

        String summary = "Imię i nazwisko: " + name + "\n" +
                         "Data wizyty: " + date + "\n" +
                         "Usługa VIP: " + (isVip ? "Tak" : "Nie");

        textSummary.setText(summary);

        btnConfirm.setOnClickListener(v -> {
            setResult(Activity.RESULT_OK);
            finish();
        });

        btnCancel.setOnClickListener(v -> {
            setResult(Activity.RESULT_CANCELED);
            finish();
        });
    }
}
