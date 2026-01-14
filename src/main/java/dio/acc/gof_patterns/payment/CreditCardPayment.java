package dio.acc.gof_patterns.payment;


public class CreditCardPayment implements PaymentStrategy{
    @Override
    public boolean process(Double amount) {
        //Simulação
        return amount != null && amount <= 5000.0;
    }
}
