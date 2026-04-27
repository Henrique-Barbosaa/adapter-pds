import java.math.BigDecimal;

public interface PaymentGateway {
    TransactionResult pay(CheckoutTransaction transaction);
}

record CheckoutTransaction(String orderId, BigDecimal amount, String customerFullName, String cardNumber) {}
record TransactionResult(boolean isApproved, String authorizationCode) {}
record LegacyPaymentData(int amountInCents, String firstName, String lastName, String panNumber) {}     

class LegacyBankSystem {
    public String submitPayment(LegacyPaymentData data) {
        System.out.println("Legacy System: Processing " + data.amountInCents() + " cents for " + data.firstName());
        return "AUTH-999-OK"; 
    }
}