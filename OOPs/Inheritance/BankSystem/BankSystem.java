package OOPs.Inheritance.BankSystem;

import java.util.Scanner;

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter Balance for Saving Account : ");
        double balance = sc.nextDouble();
        System.out.print(" Enter Rate for Saving Account : ");
        double rate = sc.nextDouble();
        System.out.print(" Enter time for Saving Account : ");
        double time = sc.nextDouble();
        SavingAcc s = new SavingAcc(balance,rate,time);
        s.calculateInterest();
        System.out.println();

        System.out.print(" Enter Balance for Current Account : ");
        double balance2 = sc.nextDouble();
        System.out.print(" Enter Rate for Current Account : ");
        double rate2 = sc.nextDouble();
        System.out.print(" Enter time for Current Account : ");
        double time2 = sc.nextDouble();
        CurrentAcc c = new CurrentAcc(balance2,rate2, time2);
        c.calculateInterest();

    }
}
