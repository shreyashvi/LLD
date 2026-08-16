package questions.parkinglot.pricing;

import questions.parkinglot.Ticket;

public class FixedPrcingSTartegy implements PricingStartegy{
    @Override
    public double calculatePrice(Ticket ticket) {
        return 50;
    }
}
