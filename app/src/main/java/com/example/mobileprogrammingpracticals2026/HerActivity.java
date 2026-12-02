package com.example.mobileprogrammingpracticals2026;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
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
        Intent giftIntent = getIntent();
        String gift = giftIntent.getStringExtra("GIFT");
        giftMessage.setText("Gift received: " + gift);

        // Determine the response based on the gift
        replySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                response = emotions[position];
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        // Reply to Him
        replyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent responseIntent = new Intent();
                responseIntent.putExtra("GIFT_RESPONSE", response);
                setResult(RESULT_OK, responseIntent);
                finish(); // Ends HerActivity and return back to HimActivity
            }
        });

    }
}