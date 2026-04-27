import java.math.BigDecimal;

public class CheckoutService {
    public static void main(String[] args) {
        
        LegacyBankSystem oldBankSystem = new LegacyBankSystem();
        
        PaymentGateway gateway = new LegacyBankAdapter(oldBankSystem);

        CheckoutTransaction transaction = new CheckoutTransaction(
            "ORD-2026",
            new BigDecimal("285.50"),
            "Fulano de Tal",
            "4111222233334444"
        );

        TransactionResult result = gateway.pay(transaction);
        
        System.out.println("Payment Approved: " + result.isApproved());
        System.out.println("Auth Code: " + result.authorizationCode());
    }
}