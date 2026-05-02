package OOPs.Inheritance.BankSystemBySuperKeyword;

class NewAccount {
    double balance;
    double accNum;
    double time;
    double rate;


    void calculateInterest (){
        System.out.println(" Account Number = " + accNum);
        System.out.println(" Interest = " + ((balance*rate*time)/100));

    }
}
class SavingAcc2 extends NewAccount{
    double rateS = 8;
    void setSavingRate(double balance,double accNum,double time){
        super.rate = this.rateS;
        super.accNum = accNum;
        super.balance = balance;
        super.time = time;
        super.calculateInterest();
    }
}

class CurrentAcc2 extends NewAccount {
    double rateC = 10;
    void setCurrentRate(double balance,double accNum,double time){
        super.rate = this.rateC;
        super.accNum = accNum;
        super.balance = balance;
        super.time = time;
        super.calculateInterest();
    }
}
