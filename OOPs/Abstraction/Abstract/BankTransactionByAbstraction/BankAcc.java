package OOPs.Abstraction.Abstract.BankTransactionByAbstraction;

abstract class BankAcc{
    abstract void calculateInterest(double a ,double b , double c);
}
class SavingAcc extends BankAcc{
    @Override
    void calculateInterest(double balance ,double rate , double time){
        System.out.println(" Saving Account Interest = " + ((balance*rate*time)/100));
    }

}
class CurrentAcc extends BankAcc {
    @Override
    void calculateInterest(double balance, double rate, double time) {
        System.out.println(" Current Account Interest = " + ((balance*rate*time)/100));
    }
}

