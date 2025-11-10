package Inheritance;

public class Lion extends Animal{
    public Lion(String name, String breed, int age) {
        super(name, breed, age);
    }

    @Override
    void makeSound() {
        System.out.println("Lion is making sound");
    }
}
