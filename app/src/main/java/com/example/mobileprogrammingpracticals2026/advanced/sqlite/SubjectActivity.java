package com.example.mobileprogrammingpracticals2026.advanced.sqlite;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mobileprogrammingpracticals2026.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import yuku.ambilwarna.AmbilWarnaDialog;

public class SubjectActivity extends AppCompatActivity {

    private List<Subject> subjectList;
    private ListView subjectListView;
    private SQLiteDBHelper sqLiteDBHelper;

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

        // Initialize SQLite
        sqLiteDBHelper = new SQLiteDBHelper(this);

        // Initialize the subject list
        this.subjectList = new ArrayList<>();
//        this.subjectList.add(new Subject(1, "Mobile Programming", Color.GREEN));
//        this.subjectList.add(new Subject(2, "Advanced Java", Color.RED));
//        this.subjectList.add(new Subject(3, "Network Programming", Color.BLUE));

        // Register adapter to ListView
        loadSubjects();

        // Register event handling for subjectAddActionButton
        subjectAddActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showSubjectDialog(null);
            }
        });

        //Register context menu
        registerForContextMenu(subjectListView);
    }

    private void loadSubjects() {
        subjectList = sqLiteDBHelper.fetchList();
        // Register adapter to ListView
        SubjectAdapter subjectAdapter = new SubjectAdapter(this, subjectList);
        subjectListView.setAdapter(subjectAdapter);
    }

    private void handleColorButton(Button colorButton, int[] selectedColor) {
        colorButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AmbilWarnaDialog colorPicker = new AmbilWarnaDialog(SubjectActivity.this,
                        selectedColor[0],
                        new AmbilWarnaDialog.OnAmbilWarnaListener() {
                            @Override
                            public void onOk(AmbilWarnaDialog dialog, int color) {
                                // User selected a color
                                selectedColor[0] = color;
                                // Update button background with chosen color
                                colorButton.setBackgroundColor(color);
                            }

                            @Override
                            public void onCancel(AmbilWarnaDialog dialog) {
                                // Color picker canceled
                            }
                        });
                colorPicker.show();
            }
        });
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.subject_options, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        Subject selectedSubject = subjectList.get(info.position);

        int itemId = item.getItemId();
        if (itemId == R.id.subjectEditMenuItem) {
            //Show Edit Dialog
            showSubjectDialog(selectedSubject);
            return true;
        } else if (itemId == R.id.subjectDeleteMenuItem) {
//            this.subjectList.remove(selectedSubject);
            sqLiteDBHelper.delete(selectedSubject.getId());
            // Refresh the list
            loadSubjects();
            return true;
        } else {
            return super.onContextItemSelected(item);
        }
    }

    private void showSubjectDialog(@Nullable Subject subject) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.subject_add_dialog_view, null);
        builder.setView(dialogView);

        EditText nameEditText = dialogView.findViewById(R.id.subjectNameEditText);
        Button colorButton = dialogView.findViewById(R.id.subjectColorButton);

        final int[] selectedColor = {subject == null ? Color.RED : subject.getColor()};
        if (subject != null) {
            nameEditText.setText(subject.getName());
            colorButton.setBackgroundColor(selectedColor[0]);
        }

        // Show Color Picker when button is clicked
        handleColorButton(colorButton, selectedColor);

        builder.setPositiveButton("Save", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

                String name = nameEditText.getText().toString();
                int color = selectedColor[0];

                if (!name.isEmpty()) {
                    //Add new
                    if (subject == null) {
//                        subjectList.add(new Subject(color, name, color));
                        sqLiteDBHelper.add(new Subject(color, name, color));
                    }
                    //Update existing
                    else {
                        int index = subjectList.indexOf(subject);
                        if (index >= 0) {
                            Subject subject1 = subjectList.get(index);
                            subject1.setName(name);
                            subject1.setColor(selectedColor[0]);

                            sqLiteDBHelper.update(subject1);
                        }
                    }

                    loadSubjects(); // Refresh the list
                } else {
                    Toast.makeText(getApplicationContext(), "Please fill in the subject name", Toast.LENGTH_SHORT).show();
                }
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.create().show();
    }


}