package OOPs.Encapsulation.TemperatureConversion;

public class Temperature {
    //private Celsius
    //Setter - must not allow values below -273.15(absolute zero)
    //getter - return both Celsius and convert to Fahrenheit
    private double tempInF;
    private double tempInCel;// = (tempInF* 9/5.0) + 32;

    //Setter
    void setTempInCel(double c){
        if (c >= -273.15){
            this.tempInCel = c;
            this.tempInF = (c-32)*5/9.0;
        }else{
            System.out.println("Not Valid");
        }
    }

    //getter
     void getTempInF() {
        // tempInCel = (tempInF* 9/5.0) + 32;
         System.out.println(" Temperature in Fahrenheit = " + tempInF + "F");
         System.out.println(" Temperature in Celsius = " + tempInCel + "°C");

    }
}
