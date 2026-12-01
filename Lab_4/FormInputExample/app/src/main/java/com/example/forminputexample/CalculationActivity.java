package com.example.forminputexample;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CalculationActivity extends AppCompatActivity {

    private static final int MENU_ADD = 1;
    private static final int MENU_SUB = 2;

    private EditText etNum1, etNum2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculation);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);

        findViewById(R.id.btnAdd).setOnClickListener(v -> calculate(true));
        findViewById(R.id.btnSub).setOnClickListener(v -> calculate(false));

        registerForContextMenu(findViewById(R.id.calcMain));
    }

    private void calculate(boolean isAdd) {
        String s1 = etNum1.getText().toString().trim();
        String s2 = etNum2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double a = Double.parseDouble(s1);
            double b = Double.parseDouble(s2);
            double result = isAdd ? a + b : a - b;
            Toast.makeText(this,
                    format(a) + (isAdd ? " + " : " - ") + format(b) + " = " + format(result),
                    Toast.LENGTH_LONG).show();
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show();
        }
    }

    private String format(double d) {
        return d == (long) d ? String.valueOf((long) d) : String.valueOf(d);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.add(0, MENU_ADD, 0, "Add");
        menu.add(0, MENU_SUB, 1, "Sub");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        if (item.getItemId() == MENU_ADD) { calculate(true); return true; }
        if (item.getItemId() == MENU_SUB) { calculate(false); return true; }
        return super.onContextItemSelected(item);
    }
}