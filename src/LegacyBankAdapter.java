import java.math.BigDecimal;

public class LegacyBankAdapter implements PaymentGateway {
    
    private final LegacyBankSystem legacySystem;

    public LegacyBankAdapter(LegacyBankSystem legacySystem) {
        this.legacySystem = legacySystem;
    }

    @Override
    public TransactionResult pay(CheckoutTransaction transaction) {
        int cents = transaction.amount().multiply(new BigDecimal("100")).intValue();
        
        String[] names = transaction.customerFullName().split(" ", 2);
        String firstName = names[0];
        String lastName = names.length > 1 ? names[1] : "";

        LegacyPaymentData legacyData = new LegacyPaymentData(
            cents,
            firstName,
            lastName,
            transaction.cardNumber()
        );

        String legacyResponse = legacySystem.submitPayment(legacyData);

        boolean isApproved = legacyResponse != null && legacyResponse.endsWith("OK");
        return new TransactionResult(isApproved, legacyResponse);
    }
}