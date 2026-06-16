package com.duygutoplu.lab1;

/*
 * Name: Duygu Toplu
 * Student ID: 57206
 * Lab: 1
 * Course: Introduction to Mobile Systems
 */

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Program 1 — Hello World.
 *
 * The launcher screen simply shows the "Hello World" label centered on the
 * screen (defined fully in the layout), so it is visible the moment the app
 * starts. The other two programs are reached from the toolbar overflow menu
 * instead of on-screen buttons, keeping this screen clean.
 */
public class HelloActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hello);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.programs, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_greeting) {
            openScreen(GreetingActivity.class);
            return true;
        }
        if (id == R.id.action_game) {
            openScreen(GuessGameActivity.class);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void openScreen(Class<?> target) {
        startActivity(new Intent(this, target));
    }
}
