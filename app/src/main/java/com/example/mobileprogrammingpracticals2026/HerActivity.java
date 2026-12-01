package com.example.mobileprogrammingpracticals2026;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HerActivity extends AppCompatActivity {

    private String response;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_her);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView giftMessage = findViewById(R.id.giftMessage);
        Spinner replySpinner = findViewById(R.id.replySpinner);
        Button replyBtn = findViewById(R.id.replyBtn);

        String[] emotions = getResources().getStringArray(R.array.emotions);

        // Retrieve the gift from Him

        // Determine the response based on the gift

        // Reply to Him
    }
}