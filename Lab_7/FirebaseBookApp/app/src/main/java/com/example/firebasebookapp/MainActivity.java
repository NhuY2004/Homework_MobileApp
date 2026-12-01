package com.example.firebasebookapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {
    FirebaseDatabase database = null;
    private EditText etTitle, etISBN, etPrice;
    private Button btnAddBook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTitle = findViewById(R.id.editTextText);
        etISBN = findViewById(R.id.editTextText2);
        etPrice = findViewById(R.id.editTextText3);
        btnAddBook = findViewById(R.id.button5);

        btnAddBook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Book b = new Book();
                b.setBookTitle(etTitle.getText().toString());
                b.getBookISBN(etISBN.getText().toString());
                b.getBookPrice(Float.parseFloat(etPrice.getText().toString()));

                addBook(b);
            }
        });
        database = FirebaseDatabase.getInstance("https://fir-bookapp-70ea0-default-rtdb.firebaseio.com/");
    }
    private boolean addBook(Book b) {
        try {
            DatabaseReference myRef = database.getReference();

            myRef.child("books").push().setValue(b).addOnSuccessListener(new OnSuccessListener<Void>() {
                        @Override
                        public void onSuccess(Void unused) {
                            Toast.makeText(MainActivity.this, "Upload data successful.", Toast.LENGTH_SHORT).show();
                        }
                    }) .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {Toast.makeText(MainActivity.this, "Fail to upload data.", Toast.LENGTH_SHORT).show();
                        }
                    });

            return true;
        }
        catch (Exception e) {
            return false;
        }
    }
}
