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

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.mobileprogrammingpracticals2026.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class VolleyApiActivity extends AppCompatActivity {

    private final String fakeURL = "https://jsonplaceholder.typicode.com/users";

    RequestQueue queue;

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
        queue = Volley.newRequestQueue(this);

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
        progressBar.setVisibility(
                loading ? View.VISIBLE : View.GONE
        );

        getApiButton.setEnabled(!loading);
        postApiButton.setEnabled(!loading);
    }

    // GET: Retrieve users from API
    private void getUsers() {
        showLoading(true);

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET, fakeURL, null,

                response -> {
                    showLoading(false);

                    StringBuilder result = new StringBuilder();

                    for (int i = 0; i < response.length(); i++) {
                        JSONObject user = response.optJSONObject(i);

                        result.append("Name: ")
                                .append(user.optString("name"))
                                .append("\nEmail: ")
                                .append(user.optString("email"))
                                .append("\n\n");
                    }

                    resultApiTextView.setText(result.toString());

                },

                error -> {
                    showLoading(false);
                    resultApiTextView.setText("Error: " + error.getMessage());
                }
        );

        queue.<JSONArray>add(request);
    }

    // POST: Send a user to API
    private void sendUser() {
        showLoading(true);

        try {
            JSONObject user = new JSONObject();
            user.put("name", "Ram Gurung");
            user.put("email", "ram@example.com");

            JsonObjectRequest request = new JsonObjectRequest(
                    Request.Method.POST, fakeURL, user,

                    response -> {
                        showLoading(false);

                        resultApiTextView.setText(
                                "User sent successfully!\n\n" + response.toString()
                        );
                    },

                    error -> {
                        showLoading(false);

                        resultApiTextView.setText("Error: " + error.getMessage());
                    }
            );

            queue.<JSONObject>add(request);

        } catch (
                JSONException e) {
            showLoading(false);

            e.printStackTrace();
        }
    }
}