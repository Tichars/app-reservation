package dio.acc.gof_patterns.payment;

public interface PaymentStrategy {
    boolean process(Double amount);
}
