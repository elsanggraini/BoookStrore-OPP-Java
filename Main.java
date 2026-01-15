import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String bookstoreName = "Bookworm's Haven";

        ArrayList<Book> bookList = new ArrayList<>();

// ===== HOROR =====
bookList.add(new Book("Junji Ito Collection", 450000, "Horor"));
bookList.add(new Book("The Exorcist", 675000, "Horor"));
bookList.add(new Book("Bird Box", 618000, "Horor"));
bookList.add(new Book("Dracula", 590000, "Horor"));
bookList.add(new Book("It", 640000, "Horor"));
bookList.add(new Book("The Shining", 610000, "Horor"));
bookList.add(new Book("Pet Sematary", 575000, "Horor"));

// ===== SEJARAH =====
bookList.add(new Book("Forrest Gump", 525000, "Sejarah"));
bookList.add(new Book("The Diary of a Young Girl", 375000, "Sejarah"));
bookList.add(new Book("Sapiens", 720000, "Sejarah"));
bookList.add(new Book("Guns, Germs, and Steel", 690000, "Sejarah"));
bookList.add(new Book("1776", 560000, "Sejarah"));
bookList.add(new Book("The Silk Roads", 650000, "Sejarah"));
bookList.add(new Book("History of the World", 610000, "Sejarah"));

// ===== FIKSI =====
bookList.add(new Book("Anne Of Green Gables", 300000, "Fiksi"));
bookList.add(new Book("Harry Potter and the Sorcerer's Stone", 480000, "Fiksi"));
bookList.add(new Book("The Hobbit", 520000, "Fiksi"));
bookList.add(new Book("The Alchemist", 450000, "Fiksi"));
bookList.add(new Book("Percy Jackson", 470000, "Fiksi"));
bookList.add(new Book("The Hunger Games", 490000, "Fiksi"));
bookList.add(new Book("Divergent", 460000, "Fiksi"));


        Cart cart = new Cart();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("\nSelamat datang di " + bookstoreName);
                System.out.println("1. Horor");
                System.out.println("2. Sejarah");
                System.out.println("3. Fiksi");
                System.out.println("0. Lihat Keranjang & Checkout");
                System.out.print("Pilih menu: ");

                int genreChoice = scanner.nextInt();

                if (genreChoice == 0) {
                    System.out.println("\nIsi Keranjang:");
                    System.out.println(cart);
                    System.out.println("Total Harga: Rp" + cart.getTotalPrice());

                    Invoice invoice = new Invoice(cart);
                    invoice.printInvoice();

                    Payment payment = new Payment();
                    if (payment.processPayment(invoice.getTotalAmount())) {
                        cart.clear();
                        System.out.println("Terima kasih telah berbelanja di " + bookstoreName);
                        break;
                    } else {
                        System.out.println("Pembayaran gagal.");
                    }
                }

                String selectedGenre = null;
                if (genreChoice == 1) selectedGenre = "Horor";
                else if (genreChoice == 2) selectedGenre = "Sejarah";
                else if (genreChoice == 3) selectedGenre = "Fiksi";
                else {
                    System.out.println("Pilihan tidak valid.");
                    continue;
                }

                ArrayList<Book> filteredBooks = new ArrayList<>();
                for (Book book : bookList) {
                    if (book.getGenre().equalsIgnoreCase(selectedGenre)) {
                        filteredBooks.add(book);
                    }
                }

                for (int i = 0; i < filteredBooks.size(); i++) {
                    System.out.println((i + 1) + ". " + filteredBooks.get(i));
                }

                System.out.print("Pilih buku: ");
                int bookChoice = scanner.nextInt();

                if (bookChoice > 0 && bookChoice <= filteredBooks.size()) {
                    Book selectedBook = filteredBooks.get(bookChoice - 1);
                    cart.addBook(selectedBook);
                    System.out.println("Buku \"" + selectedBook.getTitle() + "\" ditambahkan ke keranjang.");
                } else {
                    System.out.println("Pilihan buku tidak valid.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid. Masukkan angka.");
                scanner.next();
            }
        }

        scanner.close();
    }
}

