package com.example.myapplication;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private Button startButton, stopButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        startButton = findViewById(R.id.startbutton);
        stopButton = findViewById(R.id.stopbutton);

        startButton.setOnClickListener(v -> new PlayMusicTask().execute());

        stopButton.setOnClickListener(v -> {
            showStopConfirmationDialog();
        });
    }

    private class PlayMusicTask extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.sound); // Replace with your music file
                mediaPlayer.setLooping(true);
                mediaPlayer.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            Toast.makeText(MainActivity.this, "המוזיקה מתנגתנת", Toast.LENGTH_SHORT).show();
        }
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
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            Toast.makeText(MainActivity.this, "המוזיקה נעצרה", Toast.LENGTH_SHORT).show();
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
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
