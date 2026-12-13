package model;

import java.util.List;

/**
 * Класс описывающий студента
 * */
public class Student {
    private static final int MIN_BOOKS = 5;

    /**
     * Имя студента
     * */
    private final String name;
    /**
     * Список книг студента
     * */
    private final List<Book> books;

    public Student(String name,List<Book> books) {
        if (books == null || books.size() < MIN_BOOKS) {
            throw new IllegalArgumentException(
                    "У студента " + name + " должно быть минимум " + MIN_BOOKS + " книг, а передано: "
                            + (books == null ? 0 : books.size()));
        }
        this.name = name;
        this.books = books;
    }

    public String getName() { return name; }
    public List<Book> getBooks() { return books; }

    @Override
    public String toString() {
        return "Student{name='" + name + "', books=" + books.size() + " шт.}";
    }
}

