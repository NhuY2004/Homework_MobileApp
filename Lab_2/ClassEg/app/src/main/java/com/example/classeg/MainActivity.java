package com.example.classeg;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Get a reference to the GUI
        TextView main = (TextView) findViewById(R.id.TextView_Main);

        /* code we are interested in */
        Student studentOne = new Student("David", 67, 20),
                studentTwo = new Student("Victoria", 85, 22);

        main.setText(studentOne.getName() + " scored " +
                studentOne.getMark() + " marks\n");
        main.append(studentTwo.getName() + " scored " +
                studentTwo.getMark() + " marks\n");
        studentOne.setMark(99);
        main.append(studentOne.getName() + " scored " +
                studentOne.getMark() + " marks\n");

        // Exercise 5: set and display age
        studentOne.setAge(21);
        studentTwo.setAge(23);

        main.append(studentOne.getName() + " is " +
                studentOne.getAge() + " years old\n");
        main.append(studentTwo.getName() + " is " +
                studentTwo.getAge() + " years old");
    }
}