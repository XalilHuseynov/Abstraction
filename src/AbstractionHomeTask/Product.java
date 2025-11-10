package AbstractionHomeTask;

public abstract class Product {
    protected String name;
    double price;


    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }


    abstract void displayInfo();
    void applyDiscount(int percent){
        System.out.println(name+"'e "+percent+" % qeder endirim olundu");
        price = price - (price * percent / 100);
        System.out.println("Hal hazirda olan qiymet "+price);
    }
}
