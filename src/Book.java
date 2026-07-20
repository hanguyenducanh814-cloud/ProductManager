public class Book extends Product {
    private String author;
    private String genre;
    private String publisher;

    public Book() {
    }

    public Book(String id, String name, double price, int quantity, String author, String genre, String publisher) {
        super(id, name, price, quantity);
        this.author = author;
        this.genre = genre;
        this.publisher = publisher;
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }

    @Override
    public void displayInfo() {
        System.out.printf("| %-8s | %-20s | %-12.2f | %-8d | Tác giả: %-15s | Thể loại: %-10s | NXB: %-12s |\n",
                getId(), getName(), getPrice(), getQuantity(), author, genre, publisher);
    }
}
