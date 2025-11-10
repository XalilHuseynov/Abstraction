package AbstractionHomeTask;

public class Clothing extends Product{
    protected char size;

    public Clothing(String name, double price, char size) {
        super(name, price);
        this.size = size;
    }

    @Override
    void displayInfo() {
        System.out.println("Paltar : "+name+" Qiymet: "+price+" Ölçü : "+size);
    }
}
