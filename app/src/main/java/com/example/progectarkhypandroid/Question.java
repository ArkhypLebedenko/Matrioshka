package com.example.progectarkhypandroid;

import java.util.List;

public class Question {
    public final String leftPart;   // текст до пропуска
    public final String rightPart;  // текст после пропуска
    public final String correct;    // правильный вариант (точно совпадает со строкой в options)
    public final List<String> options; // варианты ответов (включая правильный)

    public Question(String leftPart, String rightPart, String correct, List<String> options) {
        this.leftPart = leftPart;
        this.rightPart = rightPart;
        this.correct = correct;
        this.options = options;
    }
}
