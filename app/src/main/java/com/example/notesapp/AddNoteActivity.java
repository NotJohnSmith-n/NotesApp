package com.example.notesapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class AddNoteActivity extends AppCompatActivity {

    private static final String TAG = "AddNoteActivity";
    private EditText txtNoteName;
    private EditText txtNoteContent;
    private RadioGroup rgStorageType;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);
        Log.i(TAG, "onCreate called");

        txtNoteName = findViewById(R.id.txtNoteName);
        txtNoteContent = findViewById(R.id.txtNoteContent);
        rgStorageType = findViewById(R.id.rgStorageType);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveNote();
            }
        });
    }

    private void saveNote() {
        Log.i(TAG, "saveNote called");
        String name = txtNoteName.getText().toString().trim();
        String content = txtNoteContent.getText().toString();

        if (TextUtils.isEmpty(name)) {
            txtNoteName.setError("Būtina įvesti pavadinimą");
            return;
        }
        if (TextUtils.isEmpty(content)) {
            txtNoteContent.setError("Būtina įvesti turinį");
            return;
        }

        ArrayList<Note> existingNotes = StorageHelper.getAllNotes(this);
        for (Note note : existingNotes) {
            if (note.getName().equalsIgnoreCase(name)) {
                txtNoteName.setError("Užrašas tokiu pavadinimu jau egzistuoja!");
                return;
            }
        }

        int selectedId = rgStorageType.getCheckedRadioButtonId();

        if (selectedId == R.id.rbSharedPreferences) {
            StorageHelper.saveToPreferences(this, name, content);
            Toast.makeText(this, "Išsaugota nustatymuose", Toast.LENGTH_SHORT).show();
        } else {
            StorageHelper.saveToFile(this, name, content);
            Toast.makeText(this, "Išsaugota failų sistemoje", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}