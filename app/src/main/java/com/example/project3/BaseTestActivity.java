package com.example.project3;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

/**
 * Общая логика теста для всех классов:
 * таймер 30 секунд, вопрос + 4 варианта ответа, кнопка «Далее».
 * Вопросы задаются в наследниках (fifth, seven, MainActivity10, eleven).
 *
 * Формат вопроса: {текст, вариант1, вариант2, вариант3, вариант4, номер верного (с 0)}.
 */
public abstract class BaseTestActivity extends AppCompatActivity {

    protected TextView tv;
    protected Button bt;
    protected Button next;
    protected RadioGroup choices;
    protected TextView currentScore;
    protected TextView questionText;
    protected RadioButton choice1, choice2, choice3, choice4;

    protected int questionCount = 0;
    protected int totalCorrect = 0;
    protected boolean answered = false;
    private CountDownTimer timer;

    protected abstract String[][] getQuestions();
    protected abstract int getGrade();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fifth);

        tv = findViewById(R.id.timerView);
        bt = findViewById(R.id.startButton);
        next = findViewById(R.id.nextQuestion);
        choices = findViewById(R.id.choices);
        currentScore = findViewById(R.id.currentScore);
        questionText = findViewById(R.id.questionText);
        choice1 = findViewById(R.id.choice1);
        choice2 = findViewById(R.id.choice2);
        choice3 = findViewById(R.id.choice3);
        choice4 = findViewById(R.id.choice4);

        next.setEnabled(false);

        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bt.setVisibility(View.INVISIBLE);
                next.setEnabled(true);
                questionCount = 0;
                totalCorrect = 0;
                answered = false;
                updateQuestion();
                choices.clearCheck();
                startTimer(30);
            }
        });

        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!answered) {
                    checkAnswer();
                }
                questionCount++;
                String[][] qs = getQuestions();
                if (questionCount >= qs.length) {
                    if (timer != null) timer.cancel();
                    goFinish();
                    return;
                }
                updateQuestion();
                choices.clearCheck();
                answered = false;
                currentScore.setText("Набранный балл: " + totalCorrect * 10 + "%");
            }
        });
    }

    protected void startTimer(int seconds) {
        tv.setText(seconds + "s");
        timer = new CountDownTimer(seconds * 1000 + 100, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                tv.setText(String.valueOf(millisUntilFinished / 1000));
            }

            @Override
            public void onFinish() {
                tv.setText("Время вышло!");
                if (!answered) {
                    checkAnswer();
                }
                goFinish();
            }
        }.start();
    }

    protected void updateQuestion() {
        String[] q = getQuestions()[questionCount];
        questionText.setText(q[0]);
        choice1.setText(q[1]);
        choice2.setText(q[2]);
        choice3.setText(q[3]);
        choice4.setText(q[4]);
    }

    protected void checkAnswer() {
        answered = true;
        int checked = choices.getCheckedRadioButtonId();
        if (checked == -1) return;
        RadioButton rb = findViewById(checked);
        int idx = choices.indexOfChild(rb);
        String correct = getQuestions()[questionCount][5];
        if (String.valueOf(idx).equals(correct)) {
            totalCorrect++;
        }
    }

    protected void goFinish() {
        int percent = totalCorrect * 10;
        Intent i = new Intent(this, Finish.class);
        i.putExtra("percent", percent);
        i.putExtra("grade", getGrade());
        startActivity(i);
        finish();
    }
}
