package Inheritance;
public class Main {
    public static void main(String[] args) {
        Animal animal = new Animal("Animal","Mammals",24);
        animal.makeSound();
        System.out.println("-------------");
        Eagle grayEagle = new Eagle("Gray Eagle","Ucan",12);
        grayEagle.makeSound();
        grayEagle.printInfo();
        Lion lion = new Lion("Mr T","yeriyenler",11);


    }
}
