package com.example.mobileprogrammingpracticals2026;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mobileprogrammingpracticals2026.fragments.FragmentDemoActivity;
import com.example.mobileprogrammingpracticals2026.menus.MenuDemoActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        // Navigate to Him Activity
        ImageButton nav1Btn = findViewById(R.id.nav1Btn);
        ImageButton nav2Btn = findViewById(R.id.nav2Btn);
        ImageButton nav3Btn = findViewById(R.id.nav3Btn);

        nav1Btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent navigateToMenuIntent = new Intent(MainActivity.this, MenuDemoActivity.class);
                startActivity(navigateToMenuIntent);
            }
        });

        nav2Btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent navigateToFragmentIntent = new Intent(MainActivity.this, FragmentDemoActivity.class);
                startActivity(navigateToFragmentIntent);
            }
        });

        nav3Btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent navigationIntent = new Intent(MainActivity.this, HimActivity.class);
                startActivity(navigationIntent);
            }
        });

    }
}