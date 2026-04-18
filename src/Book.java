import java.util.Objects;

public record Book(String title, int pages, int year) {

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return pages == book.pages &&
                year == book.year &&
                Objects.equals(title, book.title);
    }

    @Override
    public String toString() {
        return String.format("Book{title='%s', pages=%d, year=%d}", title, pages, year);
    }
}