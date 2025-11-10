package Abstract;

public class CarAbstract extends Vehicle {
    public CarAbstract(String brand, String model, int productionYear) {
        super(brand, model, productionYear);
    }

    @Override
    void move() {
        System.out.println("Car is moving");
    }
}
