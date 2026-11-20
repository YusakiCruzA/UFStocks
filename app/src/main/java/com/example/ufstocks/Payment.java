package com.example.ufstocks;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Payment extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_payment);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnGcash = findViewById(R.id.button);
        Button btnPaypal = findViewById(R.id.button2);
        Button btnQr = findViewById(R.id.button3);

        btnGcash.setOnClickListener(v -> Toast.makeText(this, "Processing GCash payment...", Toast.LENGTH_SHORT).show());
        btnPaypal.setOnClickListener(v -> Toast.makeText(this, "Processing PayPal payment...", Toast.LENGTH_SHORT).show());
        btnQr.setOnClickListener(v -> Toast.makeText(this, "Opening QR Code scanner...", Toast.LENGTH_SHORT).show());
    }
}
