package model;

import java.util.Objects;

/**
 * Класс описывающий книгу
 * */
public class Book {
    /**
     * Название книги
     * */
    private final String title;
    /**
     * Количество страниц в книге
     * */
    private final int pages;
    /**
     * Год выпуска книги
     * */
    private final int year;

    public Book(String title, int pages, int year) {
        this.title = title;
        this.pages = pages;
        this.year = year;
    }

    public String getTitle() { return title; }
    public int getPages() { return pages; }
    public int getYear() { return year; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return Objects.equals(title, book.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }

    @Override
    public String toString() {
        return title + " (" + pages + " стр., " + year + " г.)";
    }
}

