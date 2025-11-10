package Inheritance;

public class Eagle extends Animal{
    public Eagle(String name, String breed, int age) {
        super(name, breed, age);
    }
    int balance=0;
    @Override
    void makeSound() {
        System.out.println("Eagle is making sound");
    }

    public int add(){
        return age+100;
    }

    public String name(){
        return name = "qaranqus";
    }
    public int add(int amount){
        return balance+=amount;
    }
    int count =0;
    public int addMoney(int amount, int count){
        balance+=amount;
        count++;
        return balance;
    }
}
