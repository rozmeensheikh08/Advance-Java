package OOPs.Encapsulation.TemperatureConversion;

import java.util.Scanner;

public class ConvertedTemperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter Temperature in Celsius : ");
        Temperature t1 = new Temperature();
        double tempInCel = sc.nextDouble();
        t1.setTempInCel(tempInCel);
        t1.getTempInF();
        sc.close();
    }
}
