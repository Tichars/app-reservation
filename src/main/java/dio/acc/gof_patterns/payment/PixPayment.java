package dio.acc.gof_patterns.payment;

public class PixPayment implements PaymentStrategy{

    @Override
    public boolean process(Double amount) {
        //Simmulação: sempre aprova
        return amount != null && amount > 0;
    }
}
