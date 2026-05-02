package OOPs.Encapsulation.OpenAccountInBank;

public class Account2 {
    String name ;
   private long moNum ;
  private int balance;
  //setter
    long setMoNum(long num){
        return moNum = num;
    }
    // setter 2
    int setBalance(int b) {
        return balance = balance + b;
    }
        //getter
        void getBalance(){
            System.out.println(" Current Balance = " + balance);
        }
        void getPersonalDetail(){
            System.out.println(" Your name = " + name );
            System.out.println(" Your Mobile Number = " + moNum);
        }


    }

