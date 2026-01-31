package DecoratorPattern;

public class Main {
    public static void main(String[] args) {
        Currency rupee = new Rupee(0.012);
        Currency dollar = new Dollar(1.0);

        USDDecorator usdDollar = new USDDecorator(dollar);

        System.out.println("Rupee:");
        System.out.println(rupee.getCurrencyDescription());
        System.out.println("Cost: " + rupee.cost(100));

        System.out.println(" ");

        System.out.println("Dollar:");
        System.out.println(dollar.getCurrencyDescription());
        System.out.println("Cost: " + dollar.cost(100));

        System.out.println(" ");

        System.out.println("USD Decorated Dollar:");
        System.out.println(usdDollar.getCurrencyDescription());
        System.out.println("Cost: " + usdDollar.cost(100));
    }
}
