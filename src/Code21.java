public class Code21 {
    public static void main(){

        //Constructor = A special method to initialize object
        //              You can pass arguments to a constructor
        //              and set up initial values

        Student student1 = new Student("USHA" , 20 , 9.5 );
        Student student2 = new Student("Vivek" , 18 , 8.5);

        System.out.println(student1.name +" " + student1.age + " " + student1.CGPA );

        System.out.println(student2.name);
        System.out.println(student2.age);
        System.out.println(student2.CGPA);

        student1.study();
        student2.study();

    }
}