package com.example.istreamapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.istreamapp.database.AppDatabase;
import com.example.istreamapp.database.User;

public class SignupActivity extends AppCompatActivity {

    private EditText editFullName, editUsername, editPassword, editConfirmPassword;
    private Button btnCreateAccount;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        db = AppDatabase.getInstance(this);

        editFullName = findViewById(R.id.editFullName);
        editUsername = findViewById(R.id.editSignupUsername);
        editPassword = findViewById(R.id.editSignupPassword);
        editConfirmPassword = findViewById(R.id.editConfirmPassword);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);

        btnCreateAccount.setOnClickListener(v -> {
            String fullName = editFullName.getText().toString().trim();
            String username = editUsername.getText().toString().trim();
            String password = editPassword.getText().toString().trim();
            String confirmPassword = editConfirmPassword.getText().toString().trim();

            if (fullName.isEmpty() || username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            if (db.appDao().getUserByUsername(username) != null) {
                Toast.makeText(this, "Username already exists", Toast.LENGTH_SHORT).show();
                return;
            }

            User user = new User();
            user.fullName = fullName;
            user.username = username;
            user.password = password;

            db.appDao().insertUser(user);

            Toast.makeText(this, "Account created successfully", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}