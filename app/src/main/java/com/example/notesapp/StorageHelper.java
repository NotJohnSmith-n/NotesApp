package com.example.notesapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Map;

public class StorageHelper {

    private static final String TAG = "StorageHelper";
    private static final String PREFS_NAME = "MyNotesPrefs";
    private static final String FILE_NAME = "MyNotesFile.txt";

    public static void saveToPreferences(Context context, String title, String content) {
        Log.i(TAG, "saveToPreferences called");
        SharedPreferences preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(title, content);
        editor.apply();
    }

    public static void saveToFile(Context context, String title, String content) {
        Log.i(TAG, "saveToFile called");
        String fileContent = title + ":::" + content + "\n";
        try (FileOutputStream fos = context.openFileOutput(FILE_NAME, Context.MODE_APPEND)) {
            fos.write(fileContent.getBytes());
        } catch (Exception e) {
            Log.e(TAG, "Error saving to file", e);
        }
    }

    public static ArrayList<Note> getAllNotes(Context context) {
        Log.i(TAG, "getAllNotes called");
        ArrayList<Note> notes = new ArrayList<>();

        SharedPreferences preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Map<String, ?> allEntries = preferences.getAll();
        for (Map.Entry<String, ?> entry : allEntries.entrySet()) {
            notes.add(new Note(entry.getKey(), entry.getValue().toString(), "PREFS"));
        }

        File file = new File(context.getFilesDir(), FILE_NAME);
        if (file.exists()) {
            try (FileInputStream fis = context.openFileInput(FILE_NAME)) {
                byte[] bytes = new byte[(int) file.length()];
                fis.read(bytes);
                String content = new String(bytes);
                String[] lines = content.split("\n");
                for (String line : lines) {
                    if (line.contains(":::")) {
                        String[] parts = line.split(":::");
                        if (parts.length == 2) {
                            notes.add(new Note(parts[0], parts[1], "FILE"));
                        }
                    }
                }
            } catch (Exception e) {
                Log.e(TAG, "Error reading file", e);
            }
        }
        return notes;
    }

    public static void deleteNote(Context context, Note note) {
        Log.i(TAG, "deleteNote called for: " + note.getName());

        if (note.getStorageType().equals("PREFS")) {
            SharedPreferences preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            preferences.edit().remove(note.getName()).apply();
        } else {
            rewriteFileWithoutNote(context, note.getName());
        }
    }

    private static void rewriteFileWithoutNote(Context context, String noteName) {
        ArrayList<Note> allNotes = getAllNotes(context);
        context.deleteFile(FILE_NAME);
        for (Note n : allNotes) {
            if (!n.getName().equals(noteName) && n.getStorageType().equals("FILE")) {
                saveToFile(context, n.getName(), n.getContent());
            }
        }
    }
}