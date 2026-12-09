package com.example.mobileprogrammingpracticals2026.advanced.sqlite;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mobileprogrammingpracticals2026.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class SubjectActivity extends AppCompatActivity {

    private ListView subjectListView;
    private List<Subject> subjectList;
    private SubjectAdapter subjectAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_subject);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get object references of Views
        subjectListView = findViewById(R.id.subjectList);
        FloatingActionButton subjectAddActionButton = findViewById(R.id.subjectAddActionButton);

        // Initialize the subject list
        this.subjectList = new ArrayList<>();
        this.subjectList.add(new Subject(1, "Mobile Programming", Color.GREEN));
        this.subjectList.add(new Subject(2, "Advanced Java", Color.RED));
        this.subjectList.add(new Subject(3, "Network Programming", Color.BLUE));

        // Register adapter to ListView



    }
}