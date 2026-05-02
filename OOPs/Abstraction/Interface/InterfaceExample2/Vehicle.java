package OOPs.Abstraction.Interface.InterfaceExample2;

interface Vehicle{
    void start();
    void stop();
}
class Car implements Vehicle {
    public void start() {
        System.out.println(" Car is start !");
    }
    public void stop() {
        System.out.println(" Car is stop !");
    }
}
class Bike implements Vehicle {
    public void start() {
        System.out.println(" Bike is start !");
    }

    public void stop() {
        System.out.println(" Bike is stop !");
    }
}
