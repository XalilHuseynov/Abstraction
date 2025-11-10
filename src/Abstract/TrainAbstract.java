package Abstract;

public class TrainAbstract extends Vehicle {

    public TrainAbstract(String brand, String model, int productionYear) {
        super(brand, model, productionYear);
    }
    @Override
    void move() {
        System.out.println("Train is moving");
    }


}
