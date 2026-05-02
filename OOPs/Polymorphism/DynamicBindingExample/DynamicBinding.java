package OOPs.Polymorphism.DynamicBindingExample;

class Employee{
    void work(){
        System.out.println(" working ");
    }
}
class Developer extends Employee{
    @Override
    void work(){
        System.out.println("Developer is working..!");
    }
}
class Manager extends Employee{
    @Override
    void work(){
        System.out.println("Manager is working..!");
    }
}


public class DynamicBinding {
    public static void main(String[] args) {
//        Developer d = new Developer();
//        d.work();
//        Manager m = new Manager();
//        m.work();

        Employee e;
        e = new Developer();
        e.work();
        e = new Manager();
        e.work();

    }
}
