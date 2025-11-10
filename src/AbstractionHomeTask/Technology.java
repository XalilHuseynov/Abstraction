package AbstractionHomeTask;

public class Technology extends Product{
    protected String warrantyTime;
    public Technology(String name, double price, String warrantyTime) {
        super(name, price);
        this.warrantyTime = warrantyTime;
    }
    @Override
    void displayInfo() {
        System.out.println("Technology product : "+name+" Price : "+price+" Warranty time : "+warrantyTime);
    }
}
