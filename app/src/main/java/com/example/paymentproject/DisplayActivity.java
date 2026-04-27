package com.example.paymentproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DisplayActivity extends AppCompatActivity {

    private TextView tvEmail, tvUsername, tvPassword;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        tvEmail = findViewById(R.id.tvDisplayEmail);
        tvUsername = findViewById(R.id.tvDisplayUsername);
        tvPassword = findViewById(R.id.tvDisplayPassword);
        Button btnBack = findViewById(R.id.btnBack);

        dbHelper = new DatabaseHelper(this);

        // Fetch the last saved user from SQLite to demonstrate DB retrieval
        User user = dbHelper.getLastUser();

        if (user != null) {
            tvEmail.setText("Email: " + user.getEmail());
            tvUsername.setText("Username: " + user.getUsername());
            tvPassword.setText("Password: " + user.getPassword());
        } else {
            tvEmail.setText("No data found in SQLite");
        }

        btnBack.setOnClickListener(v -> finish());
    }
}