package AbstractInheritanceTaskFromAI;

public class Student extends Person{
    protected String major;
    protected int acceptanceYear;

    public Student(String name, int id, String email, String major, int acceptanceYear) {
        super(name, id, email);
        this.major = major;
        this.acceptanceYear = acceptanceYear;
    }

    @Override
    void displayInfo() {
        System.out.println("Name : "+name+" ID : "+id+" Email : "+email+" Major : "+major+" University acceptance year : "+acceptanceYear);
    }
}
