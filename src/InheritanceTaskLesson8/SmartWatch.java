package InheritanceTaskLesson8;

public class SmartWatch extends SmartDevice{
    public SmartWatch(String brand, String model) {
        super(brand, model);
    }
    public void trackHeartRate(){
        System.out.println(brand + " is calculating heart rate");
    }

}
