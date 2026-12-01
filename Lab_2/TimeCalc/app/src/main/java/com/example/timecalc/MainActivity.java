package com.example.timecalc;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText[] fields; // thứ tự khớp với START_HOUR ... END_MINUTE
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fields = new EditText[]{
                findViewById(R.id.startHour),
                findViewById(R.id.startMinute),
                findViewById(R.id.endHour),
                findViewById(R.id.endMinute)
        };
        resultText = findViewById(R.id.resultText);

        Button calculateButton = findViewById(R.id.calculateButton);
        Button clearButton = findViewById(R.id.clearButton);

        calculateButton.setOnClickListener(v -> calculate());
        clearButton.setOnClickListener(v -> clearAll());

    }

    private void calculate() {
        for (EditText field : fields) {
            field.setError(null); // xóa lỗi cũ
        }

        TimeCalculator.Result result = TimeCalculator.calculate(
                fields[TimeCalculator.START_HOUR].getText().toString(),
                fields[TimeCalculator.START_MINUTE].getText().toString(),
                fields[TimeCalculator.END_HOUR].getText().toString(),
                fields[TimeCalculator.END_MINUTE].getText().toString());

        if (result.isOk()) {
            resultText.setTextColor(0xFF2E7D32); // xanh
            resultText.setText(getResources().getQuantityString(
                    R.plurals.result_minutes, result.minutes, result.minutes));
        } else {
            String message = getString(messageFor(result.error));
            resultText.setTextColor(0xFFC62828); // đỏ
            resultText.setText(message);
            fields[result.field].setError(message);
            fields[result.field].requestFocus();
        }
    }

    private int messageFor(TimeCalculator.Error error) {
        switch (error) {
            case EMPTY:            return R.string.error_empty;
            case NOT_A_NUMBER:     return R.string.error_not_a_number;
            case HOUR_RANGE:       return R.string.error_hour_range;
            case MINUTE_RANGE:     return R.string.error_minute_range;

            case END_BEFORE_START: return R.string.error_end_before_start;
            default:               return R.string.error_empty;
        }
    }

    private void clearAll() {
        for (EditText field : fields) {
            field.setText("");
            field.setError(null);
        }
        resultText.setText("");
        fields[TimeCalculator.START_HOUR].requestFocus();
    }
}