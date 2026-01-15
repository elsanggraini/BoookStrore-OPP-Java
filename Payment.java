import java.util.Scanner;

public class Payment {

    public boolean processPayment(double amount) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan jumlah pembayaran: Rp");
        double payment = scanner.nextDouble();

        return payment >= amount;
    }
}
