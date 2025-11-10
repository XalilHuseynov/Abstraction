package AbstractInheritanceTaskFromAI;

public abstract class Person {
    protected String name;
    protected int id;
    protected String email;

    public Person(String name, int id, String email) {
        this.id=id;
        this.name = name;
        this.email = email;
    }
    abstract void displayInfo();

}
