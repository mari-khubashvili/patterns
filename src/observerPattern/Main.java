package observerPattern;

public class Main {
    public static void main(String[] args) {

        Subscriber s1 = new Subscriber("Mari");
        Subscriber s2 = new Subscriber("Nika");
        Subscriber s3 = new Subscriber("Luka");

        Blog techBlog = new Blog();
        Blog sportsBlog = new Blog();

        techBlog.addSubscriber(s1);
        techBlog.addSubscriber(s2);

        sportsBlog.addSubscriber(s2);
        sportsBlog.addSubscriber(s3);

        techBlog.newArticle("Java 21 Released!");
        sportsBlog.newArticle("Champions League Results");
    }
}
