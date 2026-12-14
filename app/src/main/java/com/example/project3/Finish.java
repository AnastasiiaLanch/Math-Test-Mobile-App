package com.example.project3;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class Finish extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_finish2);

        int percent = getIntent().getIntExtra("percent", 0);
        int grade = getIntent().getIntExtra("grade", 5);

        TextView yourScore = findViewById(R.id.yourScore);
        TextView displayHighScore = findViewById(R.id.highScore);

        yourScore.setText("Ваш балл: " + percent + "%");

        SharedPreferences prefs = getSharedPreferences("math_test", MODE_PRIVATE);
        int best = prefs.getInt("best_" + grade, 0);
        if (percent > best) {
            best = percent;
            prefs.edit().putInt("best_" + grade, best).apply();
        }
        displayHighScore.setText("Наивысший набранный балл: " + best + "%");

        Button restart = findViewById(R.id.restart);
        restart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Finish.this, Introduction.class));
                finish();
            }
        });
    }
}
