package InheritanceTaskLesson8;

public class Main {
    public static void main(String[] args) {
        SmartWatch appleWatch = new SmartWatch("Apple","Smart Watch 5");
        System.out.println(appleWatch);
        appleWatch.connectToWifi();
        System.out.println(appleWatch);
        System.out.println("\n\n");
        SmartSpeaker speaker = new SmartSpeaker("JBL","Flip 5");
        speaker.connectToWifi();
        speaker.playMusic();
        System.out.println(speaker);
        System.out.println("\n\n");
        SmartFridge fridge = new SmartFridge("Beko","ultra2025",3);
        fridge.showTemperature();
        fridge.connectToWifi();
        System.out.println(fridge);
        fridge.disconnet();
        System.out.println(fridge);

    }
}
