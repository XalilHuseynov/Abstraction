package Abstract;
public abstract class Vehicle {
    String brand;
    String model;
    int productionYear;
    public Vehicle(String brand, String model, int productionYear) {
        this.brand = brand;
        this.model = model;
        this.productionYear = productionYear;
    }
    abstract void move();
    void displayInfo(){
        System.out.println("Brand : "+brand+" model : "+model+" production year : "+productionYear);
    }


}
