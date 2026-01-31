package DecoratorPattern;

public abstract class Decorator extends Currency{
    protected Currency currency;

    public Decorator(Currency currency) {
        this.currency = currency;
    }

    public abstract String getDescription();
}
