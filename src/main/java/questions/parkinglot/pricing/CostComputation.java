package questions.parkinglot.pricing;

import questions.parkinglot.Ticket;

public class CostComputation {
    private PricingStartegy pricingStartegy;

    public CostComputation(PricingStartegy pricingStartegy){
        this.pricingStartegy = pricingStartegy;
    }

    public double computePrice(Ticket ticket) {
        return pricingStartegy.calculatePrice(ticket);
    }
}
