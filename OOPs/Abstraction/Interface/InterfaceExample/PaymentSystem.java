package OOPs.Abstraction.Interface.InterfaceExample;

 public class PaymentSystem {
     public static void main(String[] args) {
         UPI u1 = new UPI();
         u1.pay(100);
         CreditCard c1 = new CreditCard();
         c1.pay(200);
         DebitCard d1 = new DebitCard();
         d1.pay(300);
         Cash csh = new Cash();
         csh.pay(400);
     }
}
