package questions.parkinglot.payment;

public class CashPayment implements Payment {
    public boolean pay(double amount) {
        System.out.println("Payment done in cash " + amount);
        return true;
    }
}
