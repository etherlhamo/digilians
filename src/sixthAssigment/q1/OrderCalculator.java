package sixthAssigment.q1;

public class OrderCalculator {
    public int total(int price, int quantity) {
        return price * quantity;
    }

    public int total(int price, int quantity, int deliveryFee) {
        return price * quantity + deliveryFee;
    }
}