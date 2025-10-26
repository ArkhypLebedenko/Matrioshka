package com.example.progectarkhypandroid;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.progectarkhypandroid.dataBase.MyDatabaseHelper;

public class LoginRegister extends AppCompatActivity {

    private EditText editName, editEmail;
    private Button btnRegister, btnLogin;
    private MyDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_register);

        editName = findViewById(R.id.editName);
        editEmail = findViewById(R.id.editEmail);
        btnRegister = findViewById(R.id.btnRegister);
        btnLogin = findViewById(R.id.btnLogin);

        dbHelper = new MyDatabaseHelper(this);

        btnRegister.setOnClickListener(v -> handleRegister());
        btnLogin.setOnClickListener(v -> handleLogin());
    }

    private void handleRegister() {
        String name = editName.getText().toString().trim();
        String email = editEmail.getText().toString().trim().toLowerCase();

        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Introduzca nombre y email", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editEmail.setError("Email inválido");
            return;
        }

        // Проверяем, не существует ли уже такой пользователь
        if (dbHelper.checkUser(name, email)) {
            Toast.makeText(this, "Usuario ya registrado", Toast.LENGTH_SHORT).show();
            return;
        }

        // Добавляем пользователя
        dbHelper.addUser(name, email);
        Toast.makeText(this, "Usuario registrado", Toast.LENGTH_SHORT).show();
    }

    private void handleLogin() {
        String name = editName.getText().toString().trim();
        String email = editEmail.getText().toString().trim().toLowerCase();

        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Introduzca nombre y email", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editEmail.setError("Email inválido");
            return;
        }

        if (dbHelper.checkUser(name, email)) {
            Toast.makeText(this, "La sesión iniciada correctamente", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        } else {
            Toast.makeText(this, "Nombre o correo electrónico no válido", Toast.LENGTH_SHORT).show();
        }
    }
}