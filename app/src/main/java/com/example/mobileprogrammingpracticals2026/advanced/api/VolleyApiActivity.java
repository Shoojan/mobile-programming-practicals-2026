package com.example.mobileprogrammingpracticals2026.advanced.api;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mobileprogrammingpracticals2026.R;

public class VolleyApiActivity extends AppCompatActivity {

    private final String fakeURL = "https://jsonplaceholder.typicode.com/users";



    ProgressBar progressBar;
    TextView resultApiTextView;
    Button getApiButton, postApiButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_volley_api);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        resultApiTextView = findViewById(R.id.resultApiTextView);
        getApiButton = findViewById(R.id.getApiButton);
        postApiButton = findViewById(R.id.postApiButton);

        progressBar = findViewById(R.id.progressBar);

        // Initialize the request queue


        getApiButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getUsers();
            }
        });

        postApiButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendUser();
            }
        });
    }

    private void showLoading(boolean loading) {
        progressBar.setVisibility(loading ? View.VISIBLE : View.GONE);

        getApiButton.setEnabled(!loading);
        postApiButton.setEnabled(!loading);
    }

    // GET: Retrieve users from API
    private void getUsers() {

    }

    // POST: Send a user to API
    private void sendUser() {

    }
}