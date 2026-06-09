package com.example.rezerwacja;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "extra_name";
    public static final String EXTRA_DATE = "extra_date";
    public static final String EXTRA_VIP = "extra_vip";

    private EditText editName;
    private EditText editDate;
    private CheckBox checkVip;
    private Button btnNext;

    private final ActivityResultLauncher<Intent> summaryLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK) {
                    Toast.makeText(this, getString(R.string.toast_ok), Toast.LENGTH_LONG).show();
                } else if (result.getResultCode() == Activity.RESULT_CANCELED) {
                    Toast.makeText(this, getString(R.string.toast_canceled), Toast.LENGTH_LONG).show();
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editName = findViewById(R.id.editName);
        editDate = findViewById(R.id.editDate);
        checkVip = findViewById(R.id.checkVip);
        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();
            String date = editDate.getText().toString().trim();
            boolean isVip = checkVip.isChecked();

            if (name.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, getString(R.string.error_empty), Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            intent.putExtra(EXTRA_DATE, date);
            intent.putExtra(EXTRA_VIP, isVip);
            
            summaryLauncher.launch(intent);
        });
    }
}