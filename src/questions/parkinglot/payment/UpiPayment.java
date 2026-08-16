package questions.parkinglot.payment;

public class UpiPayment implements Payment{
    public boolean pay(double amount) {
        System.out.println("Payment done via upi " + amount);
        return true;
    }
}
