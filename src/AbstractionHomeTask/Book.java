package AbstractionHomeTask;

public class Book extends Product{
    protected String author;

    public Book(String name, double price, String author) {
        super(name, price);
        this.author = author;
    }

    @Override
    void displayInfo() {
        System.out.println("Name : "+name+" Price : "+price+" Author : "+author);
    }
}
