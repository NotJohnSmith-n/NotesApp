package com.example.notesapp;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class DeleteNoteActivity extends AppCompatActivity {

    private static final String TAG = "DeleteNoteActivity";
    private Spinner spinnerNotes;
    private Button btnDelete;
    private ArrayList<Note> noteList;
    private ArrayAdapter<Note> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_note);
        Log.i(TAG, "onCreate called");

        spinnerNotes = findViewById(R.id.spinnerNotes);
        btnDelete = findViewById(R.id.btnDelete);

        loadSpinnerData();

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteSelectedNote();
            }
        });
    }

    private void loadSpinnerData() {
        Log.i(TAG, "loadSpinnerData called");
        noteList = StorageHelper.getAllNotes(this);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, noteList);
        spinnerNotes.setAdapter(adapter);
    }

    private void deleteSelectedNote() {
        Log.i(TAG, "deleteSelectedNote called");
        Note selectedNote = (Note) spinnerNotes.getSelectedItem();

        if (selectedNote != null) {
            StorageHelper.deleteNote(this, selectedNote);
            Toast.makeText(this, "Užrašas ištrintas", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Nepasirinktas joks užrašas", Toast.LENGTH_SHORT).show();
        }
    }
}