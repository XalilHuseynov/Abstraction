package AbstractInheritanceTaskFromAI;

public class Teacher extends Person{
    protected String department;
    protected String title;

    public Teacher(String name, int id, String email, String department, String title) {
        super(name, id, email);
        this.department = department;
        this.title = title;
    }

    @Override
    void displayInfo() {
        System.out.println("Name : "+name+" ID : "+id+" Email : "+email+" Department : "+department+" Title : "+title);
    }
}
