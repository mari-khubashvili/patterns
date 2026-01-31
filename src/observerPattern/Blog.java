package observerPattern;
import java.util.ArrayList;
import java.util.List;

public class Blog {
    private String article;
    private List<Subscriber> subscribers;

    public Blog() {
        subscribers = new ArrayList<>();
    }

    public void addSubscriber(Subscriber s) {
        subscribers.add(s);
    }

    public void removeSubscriber(Subscriber s) {
        subscribers.remove(s);
    }

    public void notifySubscribers() {
        for (Subscriber s : subscribers) {
            s.update(article);
        }
    }

    public void newArticle(String article) {
        this.article = article;
        System.out.println("\nNew article published: " + article);
        notifySubscribers();
    }
}
