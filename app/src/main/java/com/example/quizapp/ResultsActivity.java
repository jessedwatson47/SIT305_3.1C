package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_results);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Elements
        TextView nameEl = findViewById(R.id.results_name);
        TextView scoreEl = findViewById(R.id.results_score);
        Button newQuizBtn = findViewById(R.id.results_new_quiz_button);
        Button finishBtn = findViewById(R.id.results_finish_button);

        // Get vals & set UI
        String name = getIntent().getStringExtra("name");
        int score = getIntent().getIntExtra("score", 0);
        nameEl.setText("Congratulations " + name + "!");
        scoreEl.setText(score + "/5");

        // Listeners
        newQuizBtn.setOnClickListener(v ->
        {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("name", name);
            startActivity(intent);
        });

        finishBtn.setOnClickListener(v ->
        {
            this.finishAffinity();
        });


    }
}