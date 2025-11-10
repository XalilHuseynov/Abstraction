package AbstractInheritanceTaskFromAI;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("The emails you enter will be validated (must contain the @ symbol and the .com extension).");
        String emailTeacher = getValidMail("Enter teacher's email : ");
        String emailStudent1 = getValidMail("Enter first student's email : ");
        String emailStudent2 = getValidMail("Enter Second student's email : ");

        Teacher teacher= new Teacher("Farid",120452,emailTeacher,"Information technologies","Professor");
        Student student1 = new Student("Azer",462158,emailStudent1,"IT",2021);
        Student student2 = new Student("Camal",942870,emailStudent2,"Developing",2023);
        teacher.displayInfo();
        student1.displayInfo();
        student2.displayInfo();
        Course courseFront = new Course("Front end development",125263,teacher);

        if(Course.setStudentCalled){
            courseFront.showCourseInfo();
        }else{
            System.out.println("To show Course info call setStudentsToCourse() method");
        }

    }

    public static boolean checkingEmail(String eMail){
        boolean isThereAt=false;
        boolean isDotCom=true;
        for(int i=0;i<eMail.length();i++){
            if(eMail.charAt(i)=='@'){
                isThereAt=true;
                break;
            }
        }
        int counter=0;
        String mailEnd=".com";
        for(int i =eMail.length()-4;i<eMail.length();i++){
            if(eMail.charAt(i)!=mailEnd.charAt(counter)){
                isDotCom=false;
                break;
            }
            counter++;
        }
        if(isDotCom && isThereAt){
            return true;
        }else{
            return false;
        }

    }
    public static String getValidMail(String message){
        boolean checkEmail;
        Scanner input = new Scanner(System.in);
        System.out.print(message);
        String email= input.nextLine();
        checkEmail=Main.checkingEmail(email);
        while(!checkEmail){
            System.out.print("Email is invalid... please enter email again : ");
            email=input.nextLine();
            checkEmail=Main.checkingEmail(email);
        }
        return email;
    }
}
