package AbstractionHomeTask;

public class Electronic extends Product {
    protected String brand;

    public Electronic(String name, double price, String brand) {
        super(name, price);
        this.brand = brand;
    }
    @Override
    void displayInfo() {
        System.out.println("Name : "+name+" Price : "+price+" Brand : "+brand);
    }
}
