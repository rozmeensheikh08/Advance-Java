package OOPs.Polymorphism.StaticBindingExample;

class Printer{
    void print(int a){
        System.out.println(a);
    }
    void print(String a) {
        System.out.println(a);
    }
    void print(double a) {
        System.out.println(a);
    }
}


public class StaticBinding {
    public static void main(String[] args) {
        Printer p1 = new Printer();
        p1.print(5);
        p1.print(6.2);
        p1.print("User");
    }
}
