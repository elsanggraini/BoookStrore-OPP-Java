public class Book {
    private String title;
    private double price;
    private String genre;

    public Book(String title, double price, String genre) {
        this.title = title;
        this.price = price;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public String getGenre() {
        return genre;
    }

    @Override
    public String toString() {
        return title + " - Rp" + price + " (" + genre + ")";
    }
}
