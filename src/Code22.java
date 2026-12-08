class Motor{

    String model;
    String color;

    Motor(String model, String color){
        this.model = model;
        this.color = color;
    }
    void drive(){
        System.out.println("You drive the" + " " + this.color + " " + this.model);
    }

    public static void main(){


        // This method can also be done
       // Motor motor1 = new Motor("Thar" , "Black");
       // Motor motor2 = new Motor("BE6" , "Green");
       // Motor motor3 = new Motor("Fortuner" , "White");

       // motor1.drive();

        Motor[] Motors = new Motor[3];
        Motors[0] = new Motor("Thar" , "Black");
        Motors[1] = new Motor("BE6" , "Green");
        Motors[2] = new Motor("Fortuner" , "White");

        for(int i=0;i< Motors.length;i++){
            Motors[i].drive();
        }

    }
}