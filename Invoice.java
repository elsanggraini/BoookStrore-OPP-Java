public class Invoice {
    private Cart cart;

    public Invoice(Cart cart) {
        this.cart = cart;
    }

    public double getTotalAmount() {
        return cart.getTotalPrice();
    }

    public void printInvoice() {
        System.out.println("===== INVOICE =====");
        System.out.println(cart);
        System.out.println("Total: Rp" + getTotalAmount());
        System.out.println("===================");
    }
}

