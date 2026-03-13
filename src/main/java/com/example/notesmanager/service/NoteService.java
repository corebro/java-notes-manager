package com.example.notesmanager.service;

import com.example.notesmanager.model.Note;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class NoteService {
    private final List<Note> notes = new ArrayList<>();
    private int nextId = 1;

    public Note addNote(String title, String content) {
        Note note = new Note(nextId++, title, content);
        notes.add(note);
        return note;
    }

    public List<Note> getAllNotes() {
        return new ArrayList<>(notes);
    }

    public List<Note> searchNotes(String keyword) {
        String normalized = keyword.toLowerCase(Locale.ROOT);

        return notes.stream()
                .filter(note ->
                        note.getTitle().toLowerCase(Locale.ROOT).contains(normalized)
                                || note.getContent().toLowerCase(Locale.ROOT).contains(normalized))
                .collect(Collectors.toList());
    }

    public boolean deleteNoteById(int id) {
        return notes.removeIf(note -> note.getId() == id);
    }

    public boolean isEmpty() {
        return notes.isEmpty();
    }
}
