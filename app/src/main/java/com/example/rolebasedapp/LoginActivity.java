package com.example.rolebasedapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText username, password;
    Button login;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        login = findViewById(R.id.loginBtn);

        db = new DBHelper(this);

        // Dummy user insert
        db.insertUser("admin", "123", "Admin");
        db.insertUser("user", "123", "User");

        login.setOnClickListener(v -> {
            String u = username.getText().toString();
            String p = password.getText().toString();

            String role = db.checkLogin(u, p);

            if (role != null) {
                Intent i = new Intent(this, DashboardActivity.class);
                i.putExtra("role", role);
                startActivity(i);
            } else {
                Toast.makeText(this, "Invalid Login", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
