import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        try {
            var process = ProcessPayment.process(PaymentMethod.APPLE_PAYMENT);
            process.pay(new BigDecimal(1000));
        } catch (ClassNotFoundException e) {
            throw new PaymentNotFoundException(e.getMessage());
        }
    }
}