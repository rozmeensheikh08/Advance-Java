package OOPs.Inheritance;

class Shape{
    void area(double a ){
        System.out.println("Area Of Shape");
    }
    void area(double a , double b){
        System.out.println("Area Of Shape");
    }
}
class Circle extends Shape {
    @Override
    void area(double radius){
        System.out.println("Area Of Circle = " + (3.141*radius*radius));
    }
}
class Rectangle extends Shape {
    @Override
    void area(double length ,double breadth){
        System.out.println("Area of Rectangle = " + (length*breadth));
    }
}
class Triangle extends Shape {
    @Override
    void area(double base, double height) {
        System.out.println("Area of Triangle = " + ((0.5) * base * height));
    }

}

public class InheritanceExample {
    public static void main(String[] args) {
        Circle c1 = new Circle();
        c1.area(2);
        Rectangle r1 = new Rectangle();
        r1.area(3,4);
        Triangle t1 = new Triangle();
        t1.area(3 , 2.5);
    }
}
