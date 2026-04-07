package com.example.quizapp;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class QuizActivity extends AppCompatActivity {

    // State
    public int qIndex = 0;
    public int selectedAIndex = -1;
    public boolean qSubmitted = false;
    public int score = 0;

    // Elements
    public TextView welcomeEl;
    public TextView counterEl;
    public TextView questionTitleEl;
    public TextView questionDescEl;
    public ProgressBar progressBarEl;

    public Button answer1;
    public Button answer2;
    public Button answer3;

    public Button submitBtn;

    // Data
    public String[] qTitles = {
            "NBA",
            "CSS Basics",
            "AI Models",
            "Arithmetic",
            "Animals",
    };

    public String[] qDescs = {
            "Who is the GOAT?",
            "What CSS property changes the background colour?",
            "Which model is the best?",
            "What is 2+2?",
            "Which animal is the best?",
    };

    public String[][] answers = {
            {"LeBron James", "Michael Jordan", "Kobe Bryant"},
            {"background-color: xxx", "color: xxx", "background: xxx"},
            {"Gemini", "ChatGPT", "Claude"},
            {"5", "4", "2"},
            {"Dog", "Cat", "Lion"}
    };

    public int[] correctAnswers = {2, 0, 1, 1, 2};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        welcomeEl = findViewById(R.id.quiz_welcome);
        counterEl = findViewById(R.id.quiz_counter);
        questionTitleEl = findViewById(R.id.quiz_question_title);
        questionDescEl = findViewById(R.id.quiz_question_desc);

        answer1 = findViewById(R.id.quiz_button_1);
        answer2 = findViewById(R.id.quiz_button_2);
        answer3 = findViewById(R.id.quiz_button_3);

        submitBtn = findViewById(R.id.quiz_button_submit);
        progressBarEl = findViewById(R.id.quiz_progress_bar);


        // Set name
        String name = getIntent().getStringExtra("name");
        if (name == null) name = "John";
        welcomeEl.setText("Welcome " + name + "!");

        // Set counter
        counterEl.setText((qIndex + 1) + "/5");

        // Answer button clicks
        answer1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectAnswer(0);
            }
        });
        answer2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectAnswer(1);
            }
        });
        answer3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectAnswer(2);
            }
        });

        // Submit / Next button click
        submitBtn.setOnClickListener(v -> {
            if (!qSubmitted) {
                submitAnswer();
            } else {
                nextQuestion();
            }
        });

        // Load UI
        loadQuestion();

    }
    void submitAnswer()
    {
        if (selectedAIndex == -1) return;
        qSubmitted = true;

        int correctAIndex = correctAnswers[qIndex];

        Button correctBtn = getAnswerButton(correctAIndex);
        correctBtn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#90EE90")));

        if (selectedAIndex != correctAIndex)
        {
            Button wrongBtn = getAnswerButton(selectedAIndex);
            wrongBtn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#F08080")));
        }
        else
        {
            score++;
        }

        submitBtn.setText("Next");

    }

    void nextQuestion()
    {
        qIndex++;
        progressBarEl.setProgress(qIndex + 1);
        if (qIndex > 0) welcomeEl.setText("");

        if (qIndex >= qTitles.length)
        {
            Intent intent = new Intent(this, ResultsActivity.class);
            intent.putExtra("name", getIntent().getStringExtra("name"));
            intent.putExtra("score", score);
            startActivity(intent);
            finish();
            return;
        }


        loadQuestion();
    }

    void selectAnswer(int id)
    {
        if (qSubmitted) return;
        selectedAIndex = id;
        // Reset bgs
        answer1.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));
        answer2.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));
        answer3.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));

        // Highlight selected
        Button b = getAnswerButton(id);
        b.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#ADD8E6")));
    }

    Button getAnswerButton(int id)
    {
        switch (id)
        {
            case 0: return answer1;
            case 1: return answer2;
            case 2: return answer3;
        }
        return null;
    }




    void loadQuestion()
    {
        selectedAIndex = -1;
        qSubmitted = false;

        // Update UI
        counterEl.setText((qIndex + 1) + "/5");
        questionTitleEl.setText(qTitles[qIndex]);
        questionDescEl.setText(qDescs[qIndex]);

        answer1.setText(answers[qIndex][0]);
        answer2.setText(answers[qIndex][1]);
        answer3.setText(answers[qIndex][2]);

        // Reset btn colours
        answer1.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));
        answer2.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));
        answer3.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));

    }

}