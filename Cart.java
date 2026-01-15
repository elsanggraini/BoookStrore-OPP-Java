import java.util.ArrayList;

public class Cart {
    private ArrayList<Book> books;

    public Cart() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public double getTotalPrice() {
        double total = 0;
        for (Book book : books) {
            total += book.getPrice();
        }
        return total;
    }

    public void clear() {
        books.clear();
    }

    @Override
    public String toString() {
        if (books.isEmpty()) {
            return "Keranjang kosong.";
        }

        StringBuilder sb = new StringBuilder();
        for (Book book : books) {
            sb.append(book.toString()).append("\n");
        }
        return sb.toString();
    }
}
