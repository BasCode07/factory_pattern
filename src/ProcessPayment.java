import java.text.MessageFormat;

public class ProcessPayment {
    public static Payment process(PaymentMethod paymentMethod) throws ClassNotFoundException {
        switch (paymentMethod){
            case CREDIT_CARD -> {
                return new CreditCardPayment();
            }
            case GOOGLE_PAYMENT -> {
                return new GooglePayment();
            }
            case PAYPAL_PAYMENT -> {
                return new PaypalPaymant();
            }
            default -> {
                throw new PaymentNotFoundException(MessageFormat
                        .format("{0} is not currently supported as a payment method ", paymentMethod));
            }
        }
    }
}
