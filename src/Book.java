public class Book {
    private String title;
    private String author;

    public Book(String title, String author) {
        if (title == null || author == null) {
            throw new IllegalArgumentException("title/author must not be null");
        }
        this.title = title;
        this.author = author;
    }

    // getters & setters (по ТЗ — обязательно)
    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null) throw new IllegalArgumentException("title must not be null");
        this.title = title;
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) {
        if (author == null) throw new IllegalArgumentException("author must not be null");
        this.author = author;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book b = (Book) o;
        // считаем книги одинаковыми по title+author (без учёта регистра)
        return title.equalsIgnoreCase(b.title) && author.equalsIgnoreCase(b.author);
    }

    @Override
    public int hashCode() {
        return (title.toLowerCase() + "|" + author.toLowerCase()).hashCode();
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author + "'}";
    }
}