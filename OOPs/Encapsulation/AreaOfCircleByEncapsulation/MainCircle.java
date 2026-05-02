package OOPs.Encapsulation.AreaOfCircleByEncapsulation;

public class MainCircle {
    public static void main(String[] args) {

//        System.out.println(Circle.areaOfCircle());
//        Circle.aboutCircle();

        Circle c1 = new Circle();
        c1.radius = 6;
        System.out.println(c1.areaOfCircle());
        c1.aboutCircle();
    }
}
