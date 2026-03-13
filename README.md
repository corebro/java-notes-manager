# Notes Manager

Простой, но структурированный Java-проект для GitHub.  
Это консольное приложение для управления заметками: можно добавлять, смотреть, искать и удалять заметки.

## Стек
- Java 17
- Maven

## Структура
```text
src/main/java/com/example/notesmanager
├── App.java
├── model
│   └── Note.java
├── service
│   └── NoteService.java
└── ui
    └── ConsoleMenu.java
```

## Возможности
- Добавление заметки
- Просмотр всех заметок
- Поиск по ключевому слову
- Удаление заметки по id

## Запуск
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.example.notesmanager.App"
```

## Идея для развития
- Сохранение заметок в файл
- Категории и теги
- JUnit-тесты
- REST API на Spring Boot
