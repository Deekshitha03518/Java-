public class Code20 {
    public static void main(){

        //Object = An entity that holds data(attributes)
        //         and can perform actions(methods)
        //         It is a reference data type

        Car car1 = new Car();
        Car car2 = new Car();

        System.out.println(car1.make + " " + car1.model);
        System.out.println(car2.make + " " + car2.model);

        car1.start();
        System.out.println(car1.isRunning);
        car1.stop();
        System.out.println(car1.isRunning);
        car2.drive();
        car2.brake();
        System.out.println(car1.make);
        System.out.print(car1.model);
    }
}