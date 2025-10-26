package com.example.progectarkhypandroid;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ImageButton btnAlphabet = findViewById(R.id.btn_alphabet);
        ImageButton btnColors = findViewById(R.id.btn_colors);
        ImageButton btnNumbers = findViewById(R.id.btn_numbers);
        ImageButton btnLessons = findViewById(R.id.btn_lessons);



        btnAlphabet.setOnClickListener(v -> startActivity(new Intent(this, AlphabetActivity.class)));
        btnColors.setOnClickListener(v -> startActivity(new Intent(this, ColorsActivity.class)));
        btnNumbers.setOnClickListener(v -> startActivity(new Intent(this, NumbersActivity.class)));
        btnLessons.setOnClickListener(v -> startActivity(new Intent(this, LessonActivity.class)));


    }
}