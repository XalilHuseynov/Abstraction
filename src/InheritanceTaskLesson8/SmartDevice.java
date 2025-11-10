package InheritanceTaskLesson8;

public class SmartDevice {
    String brand;
    String model;
    boolean isOnline;

    public SmartDevice(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public void connectToWifi(){
        System.out.println(model+" is connected to wife");
        isOnline=true;
    }
    public void disconnet(){
        System.out.println(model+" is disconnected to wife");
        isOnline=false;
    }

    @Override
    public String toString() {
        return "SmartDevice{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", isOnline=" + isOnline +
                '}';
    }
}
