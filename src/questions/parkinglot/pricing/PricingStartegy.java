package questions.parkinglot.pricing;

import questions.parkinglot.Ticket;

public interface PricingStartegy {
    double calculatePrice(Ticket ticket);
}
