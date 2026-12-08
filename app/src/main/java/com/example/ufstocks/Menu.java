package com.example.ufstocks;

import android.os.Bundle;
import android.widget.Button;
import android.app.AlertDialog;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Menu extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        Button contact = findViewById(R.id.button5);
        contact.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Contact Us")
                    .setMessage("Contact us for questions and concerns.")
                    .setPositiveButton("OK", null)
                    .show();
        });

        Button about = findViewById(R.id.button6);
        about.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("About UFStocks")
                    .setMessage("UFStocks helps students view and reserve school uniforms.")
                    .setPositiveButton("OK", null)
                    .show();
        });

        Button news = findViewById(R.id.button7);
        news.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("News")
                    .setMessage("Check here for the latest UFStocks updates.")
                    .setPositiveButton("OK", null)
                    .show();
        });

        Button credits = findViewById(R.id.button8);
        credits.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Credits")
                    .setMessage("Developed by the UFStocks group.")
                    .setPositiveButton("OK", null)
                    .show();
        });

        Button reserve = findViewById(R.id.buttonReserve);
        reserve.setOnClickListener(v -> {
            Intent intent = new Intent(Menu.this, CruzReserve.class);
            startActivity(intent);
        });
    }
}