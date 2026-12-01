package com.example.myapplication;

import android.Manifest;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etPhone, etLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPhone = findViewById(R.id.etPhone);
        etLink  = findViewById(R.id.etLink);
        Button btnDial = findViewById(R.id.btnDial);
        Button btnOpen = findViewById(R.id.btnOpen);

        btnDial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                makeACall();
            }
        });

        btnOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openWebLink(view);
            }
        });
    }

    // Gọi điện: xin quyền lúc chạy nếu chưa có
    private void makeACall() {
        if (checkSelfPermission(Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.CALL_PHONE}, 1);
        } else {
            Intent intent = new Intent(Intent.ACTION_CALL,
                    Uri.parse("tel:" + etPhone.getText().toString()));
            startActivity(intent);
        }
    }

    // Kết quả sau khi người dùng chọn cấp quyền hoặc từ chối
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                makeACall();
            } else {
                Toast.makeText(this, "Permission Denied. Try Again!",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Mở web: bắt lỗi bằng try-catch và hiện AlertDialog
    public void openWebLink(View v) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse(etLink.getText().toString()));
            startActivity(intent);
        } catch (Exception e) {
            AlertDialog.Builder ad = new AlertDialog.Builder(MainActivity.this);
            ad.setTitle("Error");
            ad.setMessage("Error details:\n" + e.getMessage())
                    .setNeutralButton("Back", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) { }
                    });
            ad.show();
        }
    }
}