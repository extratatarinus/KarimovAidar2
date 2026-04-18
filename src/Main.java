import javax.swing.*;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath;

        if (args.length > 0) {
            filePath = args[0];
        } else {
            JFileChooser chooser = new JFileChooser(new File("."));
            chooser.setDialogTitle("Выберите файл со студентами");
            int result = chooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                filePath = chooser.getSelectedFile().getAbsolutePath();
            } else {
                System.out.println("Файл не выбран. Завершение программы.");
                return;
            }
        }

        Path path = Paths.get(filePath);
        if (!Files.exists(path)) {
            System.err.println("Файл не найден: " + filePath);
            return;
        }

        List<Student> students = StudentReader.readStudentsFromFile(filePath);

        students.stream()
                .peek(System.out::println)
                .flatMap(student -> student.books().stream())
                .distinct()
                .sorted(Comparator.comparingInt(Book::pages))
                .filter(book -> book.year() > 2000)
                .limit(3)
                .findFirst()
                .ifPresentOrElse(
                        book -> System.out.println("Год выпуска найденной книги: " + book.year() + "\n" +
                                "Название книги: " + book.title()),
                        () -> System.out.println("Такая книга отсутствует")
                );
    }
}