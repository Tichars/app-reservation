package dio.acc.gof_patterns.payment;


import dio.acc.gof_patterns.domain.PaymentMethod;

public class PaymentFactory {
    public static PaymentStrategy get(PaymentMethod method) {
        return switch (method) {
            case CREDITO -> new CreditCardPayment();
            case DEBITO  -> new DebitCardPayment();
            case PIX     -> new PixPayment();
        };
    }
}
