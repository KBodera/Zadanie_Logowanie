package com.example.zadanie_logowanie;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText email, password, repeatPassword;
    private TextView message;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            Button submitButton = findViewById(R.id.submitButton);
            email = findViewById(R.id.emailInput);
            password = findViewById(R.id.passwordInput);
            repeatPassword = findViewById(R.id.repeatPasswordInput);
            message = findViewById(R.id.message);
            message.setText("Autor: Kamil Bodera");

            submitButton.setOnClickListener(view -> {
                if (!email.getText().toString().contains("@")) {
                    message.setText("Nieprawidłowy adres email");
                } else if (!password.getText().toString().equals(repeatPassword.getText().toString())) {
                    message.setText("Hasła sie różnią");
                } else {
                    message.setText("Witaj" + email.getText().toString());
                }
            });

            return insets;
        });
    }
}