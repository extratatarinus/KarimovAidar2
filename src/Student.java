import java.util.List;

public record Student(String name, List<Book> books) {

    @Override
    public String toString() {
        return "Student{name='" + name + "', books=" + books + "}";
    }
}