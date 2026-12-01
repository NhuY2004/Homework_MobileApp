package com.example.nameentry;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText nameInput;
    private TextView greetingText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        greetingText = findViewById(R.id.greetingText);
        Button okButton = findViewById(R.id.okButton);
        Button dontPressButton = findViewById(R.id.dontPressButton);

        okButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            if (name.isEmpty()) {
                nameInput.setError(getString(R.string.error_empty_name));
            } else {
                greetingText.setText(getString(R.string.greeting, name));
            }
        });

        dontPressButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DontPressActivity.class)));
    }
}