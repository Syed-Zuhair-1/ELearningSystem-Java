package service;
import model.Payable;
/** Abstraction for creating a payment strategy. */
public interface PaymentFactory {
    Payable createPayment(String method, String customerName, String detail);
}
