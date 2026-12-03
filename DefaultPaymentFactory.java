package service;
import model.*;
/** Creates payment implementations; callers depend on PaymentFactory, not concrete classes. */
public class DefaultPaymentFactory implements PaymentFactory {
    public Payable createPayment(String method, String customerName, String detail) {
        if ("Card".equals(method)) return new CardPayment(customerName, detail);
        if ("Mobile Wallet".equals(method)) return new MobilePayment("EasyPaisa", detail);
        if ("Bank Transfer".equals(method)) return new BankTransferPayment(detail);
        return null;
    }
}
