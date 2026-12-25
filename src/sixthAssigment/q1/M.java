package sixthAssigment.q1;

public class M {
    public static void main(String[] args) {
        OrderCalculator calculator = new OrderCalculator();

        System.out.println(calculator.total(50, 3));
        System.out.println(calculator.total(50, 3, 20));

    }
}
