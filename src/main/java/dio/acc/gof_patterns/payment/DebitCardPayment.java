package dio.acc.gof_patterns.payment;

public class DebitCardPayment implements PaymentStrategy {

    @Override
    public boolean process(Double amount) {
        //Simulaçao
        return amount != null && amount <= 3000.0;
    }
}
