package OOPs.Abstraction.Abstract.AbstractionExample;

abstract class Animal{
    abstract void sound();

    void run(){
        System.out.println("Animal is Running..!!");
    }

    void sleep(){
        System.out.println("Animal is Sleeping");
    }

}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("woof..!!");
    }

    void eat(){
        System.out.println("Dog is eating..");
    }
}

