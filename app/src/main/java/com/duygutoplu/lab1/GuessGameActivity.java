package com.duygutoplu.lab1;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Program 3 — Number Guessing Game (range 1..10).
 *
 * The player only wins by guessing the secret on exactly the SECOND valid
 * attempt. Guessing it on the first try, or on the third and later, prints
 * "Correct, but not on the 2nd attempt. Try again." and silently starts a
 * fresh round. Invalid input (empty, not a number, or outside 1..10) is
 * reported but never counts as an attempt.
 */
public class GuessGameActivity extends AppCompatActivity {

    private static final int LOW = 1;
    private static final int HIGH = 10;

    private int secret;
    private int tries;

    private EditText guessField;
    private TextView message;
    private TextView counter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guess_game);

        guessField = findViewById(R.id.inputGuess);
        message = findViewById(R.id.outputMessage);
        counter = findViewById(R.id.outputCounter);

        findViewById(R.id.guessButton).setOnClickListener(view -> onGuess());

        deal();
    }

    /** Picks a new secret with Math.random() and resets the attempt counter. */
    private void deal() {
        secret = (int) (Math.random() * (HIGH - LOW + 1)) + LOW;
        tries = 0;
        refreshCounter();
    }

    private void onGuess() {
        Integer value = readValidGuess();
        if (value == null) {
            return; // an error message was already shown; attempts unchanged
        }

        tries++;
        refreshCounter();
        guessField.setText(""); // clear the box so the next guess starts fresh

        if (value < secret) {
            message.setText(R.string.game_low);
        } else if (value > secret) {
            message.setText(R.string.game_high);
        } else {
            settleCorrect();
        }
    }

    /** A correct guess: only the 2nd attempt wins; otherwise restart. */
    private void settleCorrect() {
        if (tries == 2) {
            message.setText(R.string.game_win);
        } else {
            message.setText(R.string.game_retry);
            deal();
        }
    }

    /**
     * Validates the field. Returns the number when it is a valid integer in
     * range; otherwise shows the proper message and returns null.
     */
    private Integer readValidGuess() {
        String raw = guessField.getText().toString().trim();
        if (raw.isEmpty()) {
            message.setText(R.string.game_not_number);
            return null;
        }
        int value;
        try {
            value = Integer.parseInt(raw);
        } catch (NumberFormatException ex) {
            message.setText(R.string.game_not_number);
            return null;
        }
        if (value < LOW || value > HIGH) {
            message.setText(R.string.game_out_of_range);
            return null;
        }
        return value;
    }

    private void refreshCounter() {
        counter.setText(getString(R.string.game_attempt, tries + 1));
    }
}
