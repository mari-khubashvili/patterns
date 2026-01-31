package DecoratorPattern;

public class Dollar extends Currency{
    private double value;

    public Dollar(double value) {
        this.value = value;
        this.description = "Dollar";
    }

    @Override
    public double cost(double c) {
        return c * value;
    }

}
