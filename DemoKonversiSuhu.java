/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author asus
 */
class KonversiSuhu {
    public double celciusToFahrenheit(double c) {
        return (c * 9/5) + 32;
    }
    public double celciusToReamur(double c) {
        return c * 4/5;
    }
}

class KonversiSuhu2 extends KonversiSuhu {
    public double fahrenheitToReamur(double f) {
        double c = (f - 32) * 5/9;
        return c * 4/5;
    }
}

public class DemoKonversiSuhu {
    public static void main(String[] args) {
        KonversiSuhu2 suhu = new KonversiSuhu2();
        
        double c = 100;
        double f = 212;
        
        System.out.println(c + "°C = " + suhu.celciusToFahrenheit(c) + "°F");
        System.out.println(c + "°C = " + suhu.celciusToReamur(c) + "°R");
        System.out.println(c + "°F = " + suhu.fahrenheitToReamur(f) + "°R");
    }
}