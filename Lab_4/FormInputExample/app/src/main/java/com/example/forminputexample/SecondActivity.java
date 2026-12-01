package com.example.forminputexample;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class SecondActivity extends AppCompatActivity {

    private TextView tvWelcome, tvDob;
    private Spinner spCountry;
    private Button btnPickDate, btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvWelcome = findViewById(R.id.tvWelcome);
        spCountry = findViewById(R.id.spCountry);
        btnPickDate = findViewById(R.id.btnPickDate);
        tvDob = findViewById(R.id.tvDob);
        btnSubmit = findViewById(R.id.btnSubmit);

        String name = getIntent().getStringExtra(MainActivity.EXTRA_NAME);
        String email = getIntent().getStringExtra(MainActivity.EXTRA_EMAIL);

        if (name != null) {
            String welcomeText = "Welcome, " + name;
            if (email != null && !email.isEmpty()) {
                welcomeText += " (" + email + ")";
            }
            tvWelcome.setText(welcomeText);
        }

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.countries,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCountry.setAdapter(adapter);

        btnPickDate.setOnClickListener(v -> showDatePicker());
        btnSubmit.setOnClickListener(v -> {
            Toast.makeText(this, "Form submitted successfully!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    String date = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    tvDob.setText(getString(R.string.dob_not_set).split(":")[0] + ": " + date);
                },
                year, month, day
        );
        dialog.show();
    }
}
