package com.example.forminputexample;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText nameInput, phoneInput, emailInput;
    private RadioGroup group;
    private CheckBox termsCheck;
    private Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.etName);
        phoneInput = findViewById(R.id.etPhone);
        emailInput = findViewById(R.id.etEmail);
        group = findViewById(R.id.rgWorkStatus);
        termsCheck = findViewById(R.id.cbTerms);
        saveButton = findViewById(R.id.btnSave);

        // Nút SAVE: hiện thông báo "Data saved!"
        saveButton.setOnClickListener(v ->
                Toast.makeText(getApplicationContext(), "Data saved!",
                        Toast.LENGTH_SHORT).show());
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        // lấy dữ liệu
        int radioID = group.getCheckedRadioButtonId();

        String strName = nameInput.getText().toString();
        String strPhone = phoneInput.getText().toString();
        String strEmail = emailInput.getText().toString();

        outState.putString("NAME", strName);
        outState.putString("PHONE", strPhone);
        outState.putString("EMAIL", strEmail);
        outState.putInt("WORKID", radioID);
        outState.putBoolean("TERMS", termsCheck.isChecked());

        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);

        String strName = savedInstanceState.getString("NAME");
        String strPhone = savedInstanceState.getString("PHONE");
        String strEmail = savedInstanceState.getString("EMAIL");
        int radioID = savedInstanceState.getInt("WORKID");
        boolean terms = savedInstanceState.getBoolean("TERMS");

        nameInput.setText(strName);
        phoneInput.setText(strPhone);
        emailInput.setText(strEmail);

        if (radioID != -1) {
            group.check(radioID);
        }
        termsCheck.setChecked(terms);

        Toast.makeText(getApplicationContext(),
                strName + " - " + strPhone + " - " + strEmail,
                Toast.LENGTH_SHORT).show();
    }
}