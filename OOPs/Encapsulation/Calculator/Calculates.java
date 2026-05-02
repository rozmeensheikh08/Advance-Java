package OOPs.Encapsulation.Calculator;

import java.util.Scanner;

public class Calculates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        Calc m1 = new Calc();
        System.out.print(" Enter First Number : ");
        Calc.firstNum = sc.nextDouble();
        System.out.print(" Enter Second Number : ");
        Calc.secondNum = sc.nextDouble();
        System.out.println(Calc.add());
        System.out.println(Calc.sub());
        System.out.println(Calc.multiply());
        System.out.println(Calc.division());
        sc.close();
    }
}
