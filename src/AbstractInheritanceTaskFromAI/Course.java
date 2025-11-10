package AbstractInheritanceTaskFromAI;

public class Course {
    protected String courseName;
    protected int courseCode;
    Teacher teacher;
    Student student1;
    Student student2;

    public static boolean setStudentCalled;

    public Course(String courseName, int courseCode, Teacher teacher) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.teacher = teacher;
    }

    void setStudentsToCourse(Student student1, Student student2){
        this.student1 = student1;
        this.student2 = student2;
        setStudentCalled=true;
    }

    void showCourseInfo(){
        System.out.println("Course name : "+courseName+" Course code : "+courseCode);
        System.out.println("Teacher of the course : "+teacher.name);
        System.out.println("Attended student : "+student1.name);
        System.out.println("Attended student : "+student2.name);
    }
}
