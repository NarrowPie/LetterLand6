package com.example.letterland;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class AdminActivity extends AppCompatActivity {

    private MaterialButton btnAdminBack;
    private MaterialButton btnAdminUserLogs;
    private MaterialButton btnAdminAddObject;
    private MaterialButton btnAdminDeletedLogs; // 🚀 NEW BUTTON

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        // Link UI
        btnAdminBack = findViewById(R.id.btnAdminBack);
        btnAdminUserLogs = findViewById(R.id.btnAdminUserLogs);
        btnAdminAddObject = findViewById(R.id.btnAdminAddObject);
        btnAdminDeletedLogs = findViewById(R.id.btnAdminDeletedLogs); // 🚀 LINK NEW BUTTON

        // Back Button
        btnAdminBack.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClick();
            finish();
        });

        // 1. OPEN HISTORY LOGS SCREEN
        btnAdminUserLogs.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClick();
            startActivity(new Intent(AdminActivity.this, UserLogsActivity.class));
        });

        // 2. OPEN ADD OBJECT SCREEN
        btnAdminAddObject.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClick();
            android.widget.Toast.makeText(this, "Add Object Tool coming soon...", android.widget.Toast.LENGTH_SHORT).show();
        });

        // 3. OPEN DELETED LOGS SCREEN
        btnAdminDeletedLogs.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClick();
            startActivity(new Intent(AdminActivity.this, DeletedLogsActivity.class));
        });
    }
}