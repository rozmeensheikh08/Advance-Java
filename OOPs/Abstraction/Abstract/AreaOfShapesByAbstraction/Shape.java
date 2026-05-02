package OOPs.Abstraction.Abstract.AreaOfShapesByAbstraction;

abstract class Shape{
    abstract void area(double a , double b);
}
class Circle extends Shape{
    @Override
    void area(double pi , double r){
        System.out.println("Area Of Circle = " + (pi*r*r));
    }
}
class Rectangle extends Shape{
    @Override
    void area(double l,double b){
        System.out.println("Area of Rectangle = " + (l*b));
    }
}
