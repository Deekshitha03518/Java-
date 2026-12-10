class student{
    String name;
    int marks;
    String subject;

    student(){
        name = "USHA";
        marks = 95;
        subject = "IFS";
    }

    student(String name, int marks, String subject){
        this.name = name;
        this.marks = marks;
        this.subject = subject;
    }

    void display(){
        System.out.println("Name = " + name);
        System.out.println("Student marks = " + marks);
        System.out.println("Subject name = " + subject);
    }

    void calculateResult(){
        System.out.println("Total marks: " + marks);
    }
    void calculateResult(int bonus){
        System.out.println("Total marks with bonus: " + (marks+bonus));
    }
}

class Topstudent extends student{
    Topstudent(String name , int marks , String subject){
        super(name , marks , subject);
    }

    void calculateResult(){
        int total =  super.marks+5;
        System.out.println("Total marks after 5 bonus marks: " + total);
    }
}

public class Rank {
    public static void main(String[] args){

        student s1 = new student();

        System.out.println("Student details");
        s1.display();

        s1.calculateResult();
        s1.calculateResult(10);

        Topstudent s2 = new Topstudent("VIVEK" , 80 , "Math");


        System.out.println("TopStudent details");
        s2.display();

        s2.calculateResult();

    }
}