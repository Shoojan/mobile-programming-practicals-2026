package com.example.mobileprogrammingpracticals2026.menus;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mobileprogrammingpracticals2026.R;

public class MenuDemoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_demo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView contentTextView = findViewById(R.id.menuTextView);
        Button popupButton = findViewById(R.id.popupButton);

        // Register the TextView for Context Menu
        registerForContextMenu(contentTextView);

        // Register click listener for popup menu
        popupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popupMenu = new PopupMenu(MenuDemoActivity.this, v);

                MenuInflater popupMenuInflater = popupMenu.getMenuInflater();
                popupMenuInflater.inflate(R.menu.options, popupMenu.getMenu());

                popupMenu.setOnMenuItemClickListener(
                        new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        return false;
                    }
                });
                popupMenu.show();

            }
        });

    }

    // 1. Option Menu

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater optionMenuInflater = getMenuInflater();
        optionMenuInflater.inflate(R.menu.options, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int optionItemId = item.getItemId();
        if(optionItemId == R.id.himMenu){
            Toast.makeText(
                    this,
                    "Selected HIM",
                    Toast.LENGTH_SHORT
            ).show();
        }else if(optionItemId == R.id.herMenu){
            Toast.makeText(
                    this,
                    "Selected HER",
                    Toast.LENGTH_SHORT
            ).show();
        }
        return super.onOptionsItemSelected(item);

    }

    // 2. Context Menu

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        MenuInflater contextMenuInflater = getMenuInflater();
        contextMenuInflater.inflate(R.menu.options, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int optionItemId = item.getItemId();
        if(optionItemId == R.id.himMenu){
            Toast.makeText(this, "Selected HIM", Toast.LENGTH_SHORT).show();
        }else if(optionItemId == R.id.herMenu){
            Toast.makeText(this, "Selected HER", Toast.LENGTH_SHORT).show();
        }
        return super.onContextItemSelected(item);
    }

    // 3. Popup Menu


}