package Abstract;

public class AbstractMain {
    public static void main(String[] args) {
        CarAbstract car = new CarAbstract("Skoda","Scenic",2021);
        car.move();
        car.displayInfo();
    }
}
