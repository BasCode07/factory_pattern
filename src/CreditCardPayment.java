import java.math.BigDecimal;
import java.text.MessageFormat;

public class CreditCardPayment implements Payment{
    @Override
    public void pay(BigDecimal amount) {
        System.out.println(MessageFormat.format("pay the amount of {0} with credit card payment ",amount));
    }
}
