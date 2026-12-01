 package com.example.loginapp;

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

     // Tài khoản mẫu (gán cứng cho bài tập)
     private static final String VALID_USERNAME = "admin";
     private static final String VALID_PASSWORD = "123456";

     private EditText usernameInput;
     private EditText passwordInput;
     private TextView resultText;

     @Override
     protected void onCreate(Bundle savedInstanceState) {
         super.onCreate(savedInstanceState);
         setContentView(R.layout.activity_main);

         usernameInput = findViewById(R.id.usernameInput);
         passwordInput = findViewById(R.id.passwordInput);
         resultText = findViewById(R.id.resultText);
         Button loginButton = findViewById(R.id.loginButton);

         loginButton.setOnClickListener(v -> attemptLogin());
     }

     private void attemptLogin() {
         String username = usernameInput.getText().toString().trim();
         String password = passwordInput.getText().toString();

         if (VALID_USERNAME.equals(username) && VALID_PASSWORD.equals(password)) {
             resultText.setTextColor(0xFF2E7D32); // xanh
             resultText.setText(R.string.login_success);
         } else {
             resultText.setTextColor(0xFFC62828); // đỏ
             resultText.setText(R.string.login_failed);
         }
     }
 }