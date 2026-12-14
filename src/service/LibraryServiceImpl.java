package service;

import model.Book;
import model.Student;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;


/**
 * Сервис для работы со студентами
 * */
public class LibraryServiceImpl {

    /**
     * Метод чтения из файла и создания списка студентов c книгами
     *
     * @return список студентов с именем и фамилией
     * */
    public List<Student> createStudentsWithBooksFromFiles() {
        Path path = Paths.get("src/files/students.txt");
        if (!Files.exists(path)) {
            throw new IllegalArgumentException("Файл не найден: " + path);
        }
        try {
            return Files.readAllLines(path, StandardCharsets.UTF_8).stream()
                    .filter(line -> !line.isBlank())
                    .flatMap(line -> Arrays.stream(line.split(";")))
                    .map(this::parseStudent)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения файла: " + path, e);
        }
    }

    private Student parseStudent(String line) {
        String trimLine = line.trim();

        if (trimLine.isEmpty()) {
            throw new IllegalArgumentException("Пустая запись в файле");
        }

        if (trimLine.contains(" ")) {
            throw new IllegalArgumentException(
                    "Некорректная запись \"" + line + "\": ожидается только имя без пробелов");
        }

        return new Student(trimLine, createBooksFromFile());
    }

    /**
     * Метод создания списка книг
     *
     * @return список случайных книг не менее 5 штук
     * */
    private List<Book> createBooksFromFile() {
        Path path = Paths.get("src/files/books.txt");
        if (!Files.exists(path)) {
            throw new IllegalArgumentException("Файл не найден: " + path);
        }
        try {
            List<Book> randomBooks = new ArrayList<>(Files.readAllLines(path, StandardCharsets.UTF_8).stream()
                    .filter(line -> !line.isBlank())
                    .flatMap(line -> Arrays.stream(line.split(";")))
                    .map(this::parseBook)
                    .toList());

            Collections.shuffle(randomBooks);

            int count = ThreadLocalRandom.current().nextInt(5, randomBooks.size() + 1);
            return new ArrayList<>(randomBooks.subList(0, count));
        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения файла: " + path, e);
        }
    }

    private Book parseBook(String line) {
        String trimLine = line.trim();

        if (trimLine.isEmpty()) {
            throw new IllegalArgumentException("Пустая запись в файле");
        }

        String[] bookInfo = trimLine.split(",");

        if (bookInfo.length != 3) {
            throw new IllegalArgumentException(
                    "Некорректная запись \"" + line + "\": ожидается название, страницы и год через запятую");
        }

        String title = bookInfo[0].trim();

        if (title.isEmpty()) {
            throw new IllegalArgumentException("Некорректная запись \"" + line + "\": пустое название книги");
        }

        int pages;
        int year;
        try {
            pages = Integer.parseInt(bookInfo[1].trim());
            year = Integer.parseInt(bookInfo[2].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Некорректная запись \"" + line + "\": страницы и год должны быть числами", e);
        }

        if (pages <= 0) {
            throw new IllegalArgumentException(
                    "Некорректная запись \"" + line + "\": количество страниц должно быть больше нуля");
        }

        return new Book(title, pages, year);
    }

   public void filterBooks(List<Student> students) {
       students.stream()
               .peek(System.out::println)                        // вывод каждого студента
               .flatMap(s -> s.getBooks().stream())              // все книги в один поток
               .distinct()                                       // уникальные книги (работает благодаря equals/hashCode)
               .sorted(Comparator.comparingInt(Book::getPages))  // сортировка по количеству страниц
               .filter(book -> book.getYear() > 2000)            // только книги после 2000 года
               .limit(3)                                         // ограничение тремя элементами
               .map(Book::getYear)                               // годы выпуска
               .findFirst()                                      // короткое замыкание -> Optional<Integer>
               .ifPresentOrElse(                                 // без .get(), с проверкой
                       year -> System.out.println("Год выпуска найденной книги: " + year),
                       () -> System.out.println("Такая книга отсутствует"));
   }
}
