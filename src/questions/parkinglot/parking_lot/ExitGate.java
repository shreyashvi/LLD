package questions.parkinglot.parking_lot;

import questions.parkinglot.Ticket;
import questions.parkinglot.payment.Payment;
import questions.parkinglot.pricing.CostComputation;

public class ExitGate {

    private final CostComputation costComputation;

    public ExitGate(final CostComputation costComputation) {
        this.costComputation = costComputation;
    }

    public void exit(ParkingBuilding parkingBuilding, Ticket ticket, Payment payment) {
        double amount = calculatePrice(ticket);

        boolean paymentDone = payment.pay(amount);
        if(paymentDone) {
            parkingBuilding.release(ticket);
            System.out.println("Paymenet done, parking spot released");
        } else {
            throw new RuntimeException("Payment failed");
        }
    }

    public double calculatePrice(Ticket ticket){
        return costComputation.computePrice(ticket);
    }
}
