package OOPs.Inheritance.BankSystem;

class Account {
    double balance;
    double rate;
    double time;

    Account(double balance,
            double rate,
            double time){
        this.balance = balance;
        this.rate = rate;
        this.time = time;
    }
    void calculateInterest (){
        System.out.println(" interest ");
    }
}
class SavingAcc extends Account{
    SavingAcc(double balance,
              double rate,
              double time){
        super( balance,
                rate,
                time);
    }
    @Override
    void calculateInterest(){
        System.out.println(" Saving Account Interest = " + ((balance*rate*time)/100));
    }

}
class CurrentAcc extends Account {
    CurrentAcc(double balance,
               double rate,
               double time){
        super( balance,
                rate,
                time);
    }
    @Override
    void calculateInterest() {
        System.out.println(" Current Account Interest = " + ((balance * rate * time) / 100));
    }
}
