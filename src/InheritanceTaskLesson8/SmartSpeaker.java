package InheritanceTaskLesson8;

public class SmartSpeaker extends SmartDevice{
    public SmartSpeaker(String brand, String model) {
        super(brand, model);
    }
    public void playMusic(){
        System.out.println("Speaker is playing music");
    }

}
