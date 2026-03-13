package com.example.notesmanager;

import com.example.notesmanager.service.NoteService;
import com.example.notesmanager.ui.ConsoleMenu;

public class App {
    public static void main(String[] args) {
        NoteService noteService = new NoteService();
        ConsoleMenu menu = new ConsoleMenu(noteService);
        menu.start();
    }
}
