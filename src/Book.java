public class Book extends MediaItem {
    private String chuban;
    private String isbn;
    private int pages;

    public Book(int id, String title, String author, String rating, String chuban, String isbn, int pages) {
        super(id, title, author, rating);
        this.chuban = chuban;
        this.isbn = isbn;
        this.pages = pages;
    }

    @Override
    public String getType() {
        return "Book";
    }

    @Override
    public String getDetails() {
        return String.format("Publisher: %s, ISBN: %s, Pages: %d", chuban, isbn, pages);
    }
}
