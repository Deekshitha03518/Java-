class Race {
    String carName;
    String model;
    int year;
    String color;

    Race(String carName , String model , int year , String color){
       this.carName = carName;
       this.model = model;
       this.year = year;
       this.color = color;
    }

    public String toString(){
        return this.color + " " + this.year + " " + this.model + " " + this.carName;
    }

}

public class Code23 {
    public static void main(){

        //toString() = Method inherited from the object class
        //             Used to return a string representation of an object
        //             By default, it returns a hash code as a unique identifier
        //             It can overridden to provide meaningful details

        Race race1 = new Race("Red" , "Mahindra" , 2028 , "BE6");
        Race race = new Race("Black" , "Mahindra" , 2027 , "Thar");
            System.out.println(race);
            System.out.println(race1);
        // Without toString() the car would have given the output has hashcode
    }
}