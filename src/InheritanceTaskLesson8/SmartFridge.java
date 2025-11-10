package InheritanceTaskLesson8;

public class SmartFridge extends SmartDevice{
    int coolingLevel ;
    public SmartFridge(String brand, String model, int coolingLevel ) {
        super(brand, model);
        this.coolingLevel = coolingLevel;
    }
    public void showTemperature(){
        System.out.println("Temperature  = 50 degree");
        System.out.println("Cooling level is : "+coolingLevel);
    }
}
