package OOPs.Abstraction.Interface.InterfaceExample;

interface Payment{
    void pay(double a);
}
class UPI implements Payment{
    public void pay(double u){
        System.out.println(" Payment receive by UPI = " + u);
    }
}
class CreditCard implements Payment {
    public void pay(double c) {
        System.out.println(" Payment receive by Credit Card = " + c);
    }
}
class DebitCard implements Payment {
    public void pay( double d) {
        System.out.println(" Payment receive by Debit Card = " + d);
    }
}
class Cash implements Payment {
    public void pay(double c2) {
        System.out.println(" Payment receive by Cash = " + c2);
    }
}
