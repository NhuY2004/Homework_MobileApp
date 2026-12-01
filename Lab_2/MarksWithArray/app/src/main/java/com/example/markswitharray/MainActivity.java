package com.example.markswitharray;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView main = (TextView) findViewById(R.id.TextView_Main);

        /* code we are interested in */
        main.setText("");
        int[] marks = {56, 72, 19, 65};
        String[] names = {"Ella", "Jack", "Mia","Cooper"};

        int total = 0, i=0;

        for (int m : marks) {
            main.append(names[i] + "" + m + "\n");
            total += m;
            i++;
        }
        main.append("Total is " + total);
        main.append("\nAverage is " + total / marks.length);

    }
}