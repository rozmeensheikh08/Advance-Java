package OOPs.Encapsulation.StudentEntryProgram;

import java.util.Scanner;

public class School {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter Name : ");
        Student s1 = new Student();
        String name = sc.nextLine();
        s1.setName(name);
        System.out.print(" Enter Roll number : ");
        int rollNum = sc.nextInt();
        s1.setRollNum(rollNum);
        System.out.print(" Enter Marks : ");
        int mark = sc.nextInt();
        s1.setMarks(mark);
        s1.getDetails();
    }
}
