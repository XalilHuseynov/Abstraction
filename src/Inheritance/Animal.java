package Inheritance;

public class Animal {
    protected String name;
    protected String breed;
    protected int age;

    public Animal(String name, String breed, int age) {
        this.name = name;
        this.breed = breed;
        this.age = age;
    }
    void makeSound(){
        System.out.println("Animal makes sound");
    }

    void printInfo(){
        System.out.println("Name : "+name+" Breed : "+breed+" age : "+age);
    }



}
