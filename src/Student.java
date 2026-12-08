public class Student {

    String name = "USHA";
    int age;
    double CGPA;
    boolean isEnrolled;

    Student(String name, int age , double CGPA){              //Constructor
        this.name = name;
        this.age = age;
        this.CGPA = CGPA;
        this.isEnrolled = true;
    }

    void study(){
        System.out.println(this.name + " is Studying");
    }
}
