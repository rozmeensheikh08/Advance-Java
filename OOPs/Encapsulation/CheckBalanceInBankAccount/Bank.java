package OOPs.Encapsulation.CheckBalanceInBankAccount;

import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter Amount : ");
        Account a1 = new Account();
        a1.amount = sc.nextInt();
        a1.getBalance();
        sc.close();
    }
}
