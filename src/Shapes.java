class Shape{
    double area;
    double perimeter;

    void display(){
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
    }
}
class Rectangle extends Shape{
    double length,breadth;

    Rectangle(double length,double breadth){
    this.length = length;
    this.breadth = breadth;
    }

    void calculateArea(){
        area = length*breadth;
    }
    void calculatePerimeter(){
        perimeter = 2*(length + breadth);
    }
}
class Triangle extends Shape{
    double a,b,c;

    Triangle(double a,double b,double c){
        this.a = a;
        this.b = b;
        this.c = c;
    }

    void calculatePermeter(){
        perimeter = a+b+c;
    }
    void calculateArea(){
        double s = perimeter/2;
        area = Math.sqrt(s*(s-a) * (s-b) * (s-c));
    }
}

public class Shapes {
    public static void main(){

        Rectangle r = new Rectangle(10,5);
        r.calculateArea();
        r.calculatePerimeter();

        System.out.println("Rectangle details: ");
        r.display();

        Triangle t = new Triangle(2,4,6);
        t.calculateArea();
        t.calculatePermeter();

        System.out.println("Triangle details: ");
        t.display();
    }
}

