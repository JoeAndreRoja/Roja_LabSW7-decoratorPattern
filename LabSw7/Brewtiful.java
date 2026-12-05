public class Brewtiful {
    public static void main(String[] args) {
        Coffee order1 = new BlackCoffee();
        printOrder(order1);

        Coffee order2 = new Milk(new BlackCoffee());
        printOrder(order2);

        Coffee order3 = new CaramelSyrup(new Milk(new BlackCoffee()));
        printOrder(order3);
    }

    private static void printOrder(Coffee coffee) {
        System.out.printf("Order: %s | Cost: PHP %.2f%n", coffee.getDescription(), coffee.getCost());
    }
}