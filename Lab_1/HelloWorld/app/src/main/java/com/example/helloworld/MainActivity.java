package com.example.helloworld;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;
import android.graphics.Color;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView main = findViewById(R.id.TextView_Main);

        // Increase the font size
        main.setTextSize(22);

        // Change text colour to RED
        main.setTextColor(Color.BLUE);

        int mark = 0;

        Random r = new Random();
        mark = r.nextInt(100);
        mark++;

        main.setText("Hello world");
        main.append("\nYour mark is " + mark);

        // Check the mark
        if (mark < 50) {
            main.append("\nSorry you failed");
        } else if (mark < 70) {
            main.append("\nWell done you passed");
        } else {
            main.append("\nBrilliant, you got a distinction");
        }
    }
}