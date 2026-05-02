package OOPs.Abstraction.Abstract.BankTransactionByAbstraction;


public class BankTransaction {
    public static void main(String[] args) {
        SavingAcc s = new SavingAcc();
        s.calculateInterest(5000,10,2);
        CurrentAcc c = new CurrentAcc();
        c.calculateInterest(10000,30, 4);
    }
}
