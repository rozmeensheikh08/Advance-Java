package OOPs.Encapsulation.OpenAccountInBank;

import java.util.Scanner;

public class Bank2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter your name : ");
        Account2 a1 = new Account2();
        a1.name = sc.nextLine();
        System.out.print(" Enter your number : ");
        long num = sc.nextLong();
        a1.setMoNum(num);
        System.out.print(" Enter amount : ");
        int amount = sc.nextInt();
        a1.setBalance(amount);
        a1.getBalance();
        System.out.println();
        a1.getPersonalDetail();
    }
}
