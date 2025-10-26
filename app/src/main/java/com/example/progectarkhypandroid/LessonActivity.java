package com.example.progectarkhypandroid;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LessonActivity extends AppCompatActivity {

    private TextView tvProgress, tvSentence, tvFeedback;
    private LinearLayout optionsContainer;
    private Button btnContinue;

    private List<Question> questions;
    private int index = 0;
    private final int TOTAL = 5; // сколько вопросов в серии

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson);

        tvProgress = findViewById(R.id.tv_progress);
        tvSentence = findViewById(R.id.tv_sentence);
        tvFeedback = findViewById(R.id.tv_feedback);
        btnContinue = findViewById(R.id.btn_continue);

        // если у тебя нет FlowLayout в проекте, optionsContainer должен быть LinearLayout:
        optionsContainer = findViewById(R.id.options_container);

        // Получаем вопросы (здесь — тестовые, позднее можно загрузить из БД)
        questions = sampleQuestions();

        // Ограничиваем до TOTAL
        if (questions.size() > TOTAL) questions = questions.subList(0, TOTAL);

        showQuestion(index);

        btnContinue.setOnClickListener(v -> {
            index++;
            if (index >= questions.size()) {
                Toast.makeText(this, "Урок завершён!", Toast.LENGTH_SHORT).show();
                // вернуться назад или открыть следующий экран
                finish();
                return;
            }
            showQuestion(index);
        });
    }

    private void showQuestion(int i) {
        Question q = questions.get(i);

        // прогресс
        tvProgress.setText("Вопрос " + (i + 1) + " / " + questions.size());
        tvFeedback.setText("");
        btnContinue.setEnabled(false);

        // отображаем предложение: leftPart + ____ + rightPart
        String sentence = q.leftPart + " _____ " + q.rightPart;
        tvSentence.setText(sentence);

        // клинер опций
        optionsContainer.removeAllViews();

        // динамически создаём кнопки вариантов
        for (String opt : q.options) {
            Button b = new Button(this);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.setMargins(12, 8, 12, 8);
            b.setLayoutParams(lp);
            b.setText(opt);
            b.setAllCaps(false);
            b.setBackgroundResource(android.R.drawable.btn_default_small);

            b.setOnClickListener(v -> {
                // если уже правильно ответили — не реагируем
                if (btnContinue.isEnabled()) return;

                if (opt.equals(q.correct)) {
                    // правильный ответ
                    b.setBackgroundColor(Color.parseColor("#A5D6A7")); // светло-зелёный
                    tvFeedback.setText("Правильно! Нажмите Продолжить");
                    btnContinue.setEnabled(true);
                } else {
                    // неправильный — пометим и отключим эту кнопку
                    b.setBackgroundColor(Color.parseColor("#EF9A9A")); // светло-красный
                    b.setEnabled(false);
                    tvFeedback.setText("Неправильно. Попробуйте другой вариант.");
                }
            });

            optionsContainer.addView(b);
        }
    }

    // Пример данных — позже заменишь на запрос в БД
    private List<Question> sampleQuestions() {
        List<Question> list = new ArrayList<>();

        list.add(new Question(
                "The doctor told me I could", // left
                "to work next week, but I",  // right
                "return",                    // correct
                Arrays.asList("returned", "return", "go") // options
        ));

        list.add(new Question(
                "I ___ to the store before it closed",
                "",
                "went",
                Arrays.asList("go", "went", "gone")
        ));

        list.add(new Question(
                "She has ___ her homework already",
                "",
                "finished",
                Arrays.asList("finish", "finished", "finishing")
        ));

        list.add(new Question(
                "They ___ in Moscow last year",
                "",
                "lived",
                Arrays.asList("live", "lived", "living")
        ));

        list.add(new Question(
                "He wants to ___ the problem today",
                "",
                "solve",
                Arrays.asList("solve", "solved", "solving")
        ));

        return list;
    }
}