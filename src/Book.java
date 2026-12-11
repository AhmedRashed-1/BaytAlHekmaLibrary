public class Book extends LibraryItem {
    private String author;

    public Book(int catalogueId, String title, String author) {
        super(catalogueId, title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String getTypeName() {
        return "Book";
    }

    @Override
    public double getDailyLateFee() {
        return 0.50;
    }

    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }
}
