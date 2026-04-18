import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class StudentReader {
    public static List<Student> readStudentsFromFile(String filePath) {
        List<Student> students = new ArrayList<>();
        Path path = Paths.get(filePath);
        try {
            List<String> lines = Files.readAllLines(path);
            for (String line : lines) {
                if (line.isBlank()) continue;
                String[] parts = line.split(";");
                if (parts.length < 2) continue;

                String name = parts[0].trim();
                List<Book> books = new ArrayList<>();

                for (int i = 1; i < parts.length; i++) {
                    String bookData = parts[i].trim();
                    if (bookData.isEmpty()) continue;
                    String[] bookFields = bookData.split(",");
                    if (bookFields.length != 3) continue;

                    try {
                        String title = bookFields[0].trim();
                        int pages = Integer.parseInt(bookFields[1].trim());
                        int year = Integer.parseInt(bookFields[2].trim());
                        books.add(new Book(title, pages, year));
                    } catch (NumberFormatException e) {
                        System.err.println("Ошибка парсинга числовых полей: " + bookData);
                    }
                }
                if (!books.isEmpty()) {
                    students.add(new Student(name, books));
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
        }
        return students;
    }
}