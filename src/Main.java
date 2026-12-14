import model.Student;
import service.LibraryServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        LibraryServiceImpl libraryService = new LibraryServiceImpl();
        List<Student> students = libraryService.createStudentsWithBooksFromFiles();
        if (students.isEmpty()) {
            throw new IllegalArgumentException("Cписок студентов пустой");
        }
        libraryService.filterBooks(students);
    }
}
