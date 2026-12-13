class Teacher{
    private String Name;
    private int ID;
    private String subject;

    Teacher(String Name , int ID , String subject){
        this.Name = Name;
        this.ID = ID;
        this.subject = subject;
    }

    String getName(){
        return this.Name;
    }
    int getID(){
        return this.ID;
    }
    String getsubject(){
        return this.subject;
    }

    void setsubject(String subject){
        this.subject = subject;
    }

}


public class Code27 {
    public static void main(){

        //They help protect object data and add rules for accessing or modifying them
        //GETTERS = Methods that make a feild READABLE
        //SETTERS = Methods that make a feild WRITABLE

        Teacher teacher = new Teacher("USHA" , 02 , "Social");

        teacher.setsubject("English");

        System.out.println(teacher.getName() + " " + teacher.getID() + " " + teacher.getsubject());
    }
}