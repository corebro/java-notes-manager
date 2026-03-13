package com.example.notesmanager.ui;

import com.example.notesmanager.model.Note;
import com.example.notesmanager.service.NoteService;

import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final NoteService noteService;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleMenu(NoteService noteService) {
        this.noteService = noteService;
    }

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> createNote();
                case "2" -> showAllNotes();
                case "3" -> searchNotes();
                case "4" -> deleteNote();
                case "0" -> {
                    System.out.println("Выход из программы.");
                    running = false;
                }
                default -> System.out.println("Неверный пункт меню.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Notes Manager ===");
        System.out.println("1. Добавить заметку");
        System.out.println("2. Показать все заметки");
        System.out.println("3. Поиск заметок");
        System.out.println("4. Удалить заметку");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");
    }

    private void createNote() {
        System.out.print("Введите заголовок: ");
        String title = scanner.nextLine();

        System.out.print("Введите текст заметки: ");
        String content = scanner.nextLine();

        Note note = noteService.addNote(title, content);
        System.out.println("Заметка создана: " + note);
    }

    private void showAllNotes() {
        List<Note> notes = noteService.getAllNotes();

        if (notes.isEmpty()) {
            System.out.println("Список заметок пуст.");
            return;
        }

        System.out.println("\nВсе заметки:");
        notes.forEach(System.out::println);
    }

    private void searchNotes() {
        System.out.print("Введите ключевое слово: ");
        String keyword = scanner.nextLine();

        List<Note> results = noteService.searchNotes(keyword);

        if (results.isEmpty()) {
            System.out.println("Ничего не найдено.");
            return;
        }

        System.out.println("\nРезультаты поиска:");
        results.forEach(System.out::println);
    }

    private void deleteNote() {
        if (noteService.isEmpty()) {
            System.out.println("Удалять нечего. Список пуст.");
            return;
        }

        System.out.print("Введите id заметки для удаления: ");
        String rawId = scanner.nextLine();

        try {
            int id = Integer.parseInt(rawId);
            boolean deleted = noteService.deleteNoteById(id);

            if (deleted) {
                System.out.println("Заметка удалена.");
            } else {
                System.out.println("Заметка с таким id не найдена.");
            }
        } catch (NumberFormatException e) {
            System.out.println("id должен быть числом.");
        }
    }
}
