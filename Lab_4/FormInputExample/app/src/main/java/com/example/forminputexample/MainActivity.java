package com.example.forminputexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "extra_name";
    public static final String EXTRA_EMAIL = "extra_email";

    private EditText etName, etEmail;
    private CheckBox cbAgree;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        registerForContextMenu(findViewById(R.id.main));

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        cbAgree = findViewById(R.id.cbAgree);
        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v1 -> onNextClicked());
        findViewById(R.id.btnCalculator).setOnClickListener(view ->
                startActivity(new android.content.Intent(this, CalculationActivity.class)));
    }

    private void onNextClicked() {
        String name = etName.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError(getString(R.string.err_name));
            etName.requestFocus();
            return;
        }

        // Verify the checkbox is selected
        if (!cbAgree.isChecked()) {
            Toast.makeText(this, R.string.err_agree, Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra(EXTRA_NAME, name);
        intent.putExtra(EXTRA_EMAIL, etEmail.getText().toString().trim());
        startActivity(intent);
    }

    // ---------- Options menu ----------
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.itemAdd) {
            calculateSum();
            return true;
        } else if (itemId == R.id.itemSub) {
            calculateSub();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    private void calculateSum() {
        Toast.makeText(this, "Add selected", Toast.LENGTH_SHORT).show();
    }

    private void calculateSub() {
        Toast.makeText(this, "Sub selected", Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_reset) {
            etName.setText("");
            etEmail.setText("");
            cbAgree.setChecked(false);
            return true;
        } else if (id == R.id.action_about) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.menu_about)
                    .setMessage("FormInputExample - COMP1661")
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
            return true;
        } else if (id == R.id.action_exit) {
            finishAffinity();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
