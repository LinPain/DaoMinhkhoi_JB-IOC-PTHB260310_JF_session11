package bai2;

public class PaymentTest {
    public static void main(String[] args) {
        Payment[] payments = {
                new CashPayment(150000),
                new CreditCardPayment(2500000),
                new EWalletPayment(50000)
        };

        for (Payment p : payments) {
            p.printAmount();
            p.pay();

            if (p instanceof Refundable) {
                ((Refundable) p).refund();
            }
            System.out.println("----------------------------");
        }
    }
}
