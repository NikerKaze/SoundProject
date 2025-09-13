package com.example.myapplication;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    private MediaPlayer mediaPlayer2;
    private Button startButton2;
    private Button stopButton2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        startButton2 = findViewById(R.id.startbutton2);
        stopButton2 = findViewById(R.id.stopbutton2);

        startButton2.setOnClickListener(v -> startMusicInThread());

        stopButton2.setOnClickListener(v -> {

            showStopConfirmationDialog();
        });
    }

    private void startMusicInThread() {
        new Thread(() -> {
            try {
                mediaPlayer2 = MediaPlayer.create(MainActivity2.this, R.raw.sound);
                mediaPlayer2.setLooping(true);
                mediaPlayer2.start();
                runOnUiThread(() -> Toast.makeText(MainActivity2.this, "המוזיקה מתנגנת", Toast.LENGTH_SHORT).show());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void showStopConfirmationDialog() {
        new android.app.AlertDialog.Builder(this)
                .setMessage("האם אתה בטוח?")
                .setCancelable(false)
                .setPositiveButton("כן", (dialog, id) -> stopMusic())
                .setNegativeButton("לא", null)
                .show();
    }

    private void stopMusic() {
        if (mediaPlayer2 != null) {
            mediaPlayer2.stop();
            mediaPlayer2.release();
            Toast.makeText(MainActivity2.this, "המוזיקה נעצרה", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_switch) {
            Intent intent = new Intent(MainActivity2.this, MainActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
