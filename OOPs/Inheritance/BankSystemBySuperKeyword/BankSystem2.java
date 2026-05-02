package OOPs.Inheritance.BankSystemBySuperKeyword;

import java.util.Scanner;



public class BankSystem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print(" Enter Account Number for Saving Account : ");
        double accountNum = sc.nextDouble();
        System.out.print(" Enter Balance for Saving Account : ");
        double balance = sc.nextDouble();
        System.out.print(" Enter time for Saving Account : ");
        double time = sc.nextDouble();

        SavingAcc2 s = new SavingAcc2();
        s.setSavingRate(balance, accountNum, time);

        System.out.println();

        System.out.print(" Enter Balance for Current Account : ");
        double balance2 = sc.nextDouble();
        System.out.print(" Enter Account Number for Current Account : ");
        double accountNum2 = sc.nextDouble();
        System.out.print(" Enter time for Current Account : ");
        double time2 = sc.nextDouble();

        CurrentAcc2 c = new CurrentAcc2();
        c.setCurrentRate( balance2, accountNum2, time2);
    }
}
