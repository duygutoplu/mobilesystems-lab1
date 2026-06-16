package com.duygutoplu.lab1;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Program 2 — Introduce Yourself.
 *
 * Reads the name from the input field. When the user taps "Witaj":
 *   - a non-blank name (after trimming) becomes "Witaj &lt;name&gt;"
 *   - a blank field produces exactly "Przedstaw się."
 */
public class GreetingActivity extends AppCompatActivity {

    private EditText nameField;
    private TextView output;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_greeting);

        nameField = findViewById(R.id.inputName);
        output = findViewById(R.id.outputGreeting);

        findViewById(R.id.greetButton).setOnClickListener(view -> greet());
    }

    private void greet() {
        String typed = nameField.getText().toString().trim();
        if (TextUtils.isEmpty(typed)) {
            output.setText(R.string.greeting_missing);
        } else {
            output.setText(getString(R.string.greeting_hello, typed));
        }
    }
}
