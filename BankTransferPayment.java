package model;

/** Additional payment option demonstrating Open/Closed Principle. */
public class BankTransferPayment implements Payable {
    private String accountReference;
    public BankTransferPayment(String accountReference) { this.accountReference = accountReference; }
    public double calculateAmount(double basePrice) { return basePrice; }
    public boolean processPayment(double amount) {
        return accountReference != null && accountReference.trim().length() >= 6 && amount > 0;
    }
    public String getPaymentMethod() { return "Bank Transfer"; }
}
