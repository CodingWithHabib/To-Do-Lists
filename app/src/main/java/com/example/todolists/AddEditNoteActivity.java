package com.example.todolists;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddEditNoteActivity extends AppCompatActivity {

    private EditText editTitle, editDescription;
    private Button btnSave;
    private NotesDbHelper dbHelper;

    private long noteId = -1; // default for new notes

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_note);

        // Match with your XML ids
        editTitle = findViewById(R.id.editTitle);
        editDescription = findViewById(R.id.editDescription);
        btnSave = findViewById(R.id.btnSave);

        dbHelper = new NotesDbHelper(this);

        // Check if editing
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("note_id")) {
            noteId = intent.getLongExtra("note_id", -1);
            String title = intent.getStringExtra("note_title");
            String description = intent.getStringExtra("note_description");

            editTitle.setText(title);
            editDescription.setText(description);
        }

        btnSave.setOnClickListener(v -> saveNote());
    }

    private void saveNote() {
        String title = editTitle.getText().toString().trim();
        String description = editDescription.getText().toString().trim();

        if (TextUtils.isEmpty(title)) {
            editTitle.setError("Title required");
            return;
        }

        String currentTime = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
                .format(new Date());

        if (noteId == -1) {
            // New note
            long id = dbHelper.insertNote(title, description, currentTime);
            if (id > 0) {
                Toast.makeText(this, "Note added", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error adding note", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Update existing
            int rows = dbHelper.updateNote(noteId, title, description, currentTime);
            if (rows > 0) {
                Toast.makeText(this, "Note updated", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error updating note", Toast.LENGTH_SHORT).show();
            }
        }

        setResult(RESULT_OK);
        finish();
    }
}
