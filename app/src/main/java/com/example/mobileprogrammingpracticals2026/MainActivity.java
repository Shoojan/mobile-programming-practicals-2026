package com.example.mobileprogrammingpracticals2026;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileprogrammingpracticals2026.advanced.api.VolleyApiActivity;
import com.example.mobileprogrammingpracticals2026.advanced.sqlite.SubjectActivity;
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
        ImageButton nav4Btn = findViewById(R.id.nav4Btn);

        nav1Btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                        MainActivity.this);
                alertDialogBuilder
                        .setTitle("Are you sure?")
                        .setMessage("Do you want to navigate to Menu Page?")
                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                Intent navigateToMenuIntent = new Intent(MainActivity.this, MenuDemoActivity.class);
                                startActivity(navigateToMenuIntent);
                            }
                        })
                        .setNegativeButton("No", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                finish();
                            }
                        });

                AlertDialog alertDialog = alertDialogBuilder.create();
                alertDialog.show();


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

        nav4Btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(
                        MainActivity.this)
                        .setTitle("Choose")
                        .setMessage("Where would you like to go?")
                        .setPositiveButton("API Demo", (dialog, which) -> {
                            Intent navigationIntent = new Intent(MainActivity.this, VolleyApiActivity.class);
                            startActivity(navigationIntent);
                        })
                        .setNegativeButton("SQLite Demo", (dialog, which) -> {
                            Intent navigationIntent = new Intent(MainActivity.this, SubjectActivity.class);
                            startActivity(navigationIntent);
                        })
                        .create()
                        .show();
            }
        });

    }
}