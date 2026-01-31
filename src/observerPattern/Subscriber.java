package observerPattern;

public class Subscriber {
    private String name;

    public Subscriber(String name) {
        this.name = name;
    }

    public void update(String article) {
        System.out.println("Subscriber " + name + " notified about new article: " + article);
    }
}
