package DecoratorPattern;

public class USDDecorator extends Decorator{

    public USDDecorator(Currency currency) {
        super(currency);
    }

    @Override
    public String getDescription() {
        return currency.getCurrencyDescription() + " (United States Dollar)";
    }

    @Override
    public double cost(double c) {
        return currency.cost(c);
    }
}
