package com.example.notesapp;

public class Note {
    private String name;
    private String content;
    private String storageType;

    public Note(String name, String content, String storageType) {
        this.name = name;
        this.content = content;
        this.storageType = storageType;
    }

    public String getName() { return name; }
    public String getContent() { return content; }
    public String getStorageType() { return storageType; }

    @Override
    public String toString() {
        return name;
    }
}