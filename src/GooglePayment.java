import java.math.BigDecimal;
import java.text.MessageFormat;

public class GooglePayment implements Payment{
    @Override
    public void pay(BigDecimal amount) {
        System.out.println(MessageFormat.format("pay the amount of {0} with google payment ",amount));
    }
}
