//abstract = Used to define classes and methods
//           Abstraction is the process of hiding implementation details
//           and only showing the essential features
//           Abstract classes can't be instantiated directly
//           can contain 'abstract' methods (which must be implemented)
//           can contain 'concrete' methods (which are inherited)


abstract class Employee {
    String name;
    int id;

    abstract void calculateSalary();
    abstract void displayInfo();
}

class Manager extends Employee{
    double salary;

    Manager(String name , int id , double salary){
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    void calculateSalary(){
        System.out.println("Manager salary: " + salary);
    }
    void displayInfo(){
        System.out.println("Employee name: " + name);
        System.out.println("Employee id: " + id);
        System.out.println("Employee Role = Manager");
    }
}
class Programmer extends Employee{
    double salary;

    Programmer(String name , int id , double salary){
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    void calculateSalary(){
        System.out.println("Total salary: " + salary);
    }
    void displayInfo(){
        System.out.println("Employee name: " + name);
        System.out.println("Employee id: " + id);
        System.out.println("Employee Role = Programmer");
    }
}

public class Company{
    public static void main(){

        Manager m = new Manager("USHA" , 02 ,50000);
        m.calculateSalary();
        m.displayInfo();

        Programmer p = new Programmer("Vivek" , 04 ,15000);
        p.calculateSalary();
        p.displayInfo();
    }
}