package example.btvn3;

public class Main {
    public static void main(String[] args) {
        Computer c = new Computer();

        double price1 = c.calculatePrice(1000);
        System.out.println("Final Price = " + price1);

        System.out.println();

        double price2 = c.calculatePrice(1000, 100);
        System.out.println("Final Price = " + price2);

        System.out.println();

        double price3 = c.calculatePrice(1000, 100, 50);
        System.out.println("Final Price = " + price3);
    }
}
