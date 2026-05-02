package OOPs.Encapsulation.AreaOfCircleByEncapsulation;

class Circle{
    double radius ;
    double pi = 3.14;
    String name = " My Circle is green ";

    double areaOfCircle(){
        return pi*radius*radius;
    }
    void aboutCircle(){
        System.out.println(name);
    }

}
