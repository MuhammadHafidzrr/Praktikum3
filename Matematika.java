/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author asus
 */

// Simpan dengan nama Matematika.java

class MatematikaDasar {
    public int pertambahan(int a, int b) {
        return a + b;
    }
    public int pengurangan(int a, int b) {
        return a - b;
    }
    public int perkalian(int a, int b) {
        return a * b;
    }
    public int pembagian(int a, int b) {
        return a / b;
    }
}

class Matematika2 extends MatematikaDasar {
    public int modulus(int a, int b) {
        return a % b;
    }
}

public class Matematika {
    public static void main(String[] args) {
        Matematika2 mtk = new Matematika2();

        System.out.println("Pertambahan : 20 + 10 = " + mtk.pertambahan(20, 10));
        System.out.println("Pengurangan : 10 - 5 = " + mtk.pengurangan(10, 5));
        System.out.println("Perkalian   : 10 * 3 = " + mtk.perkalian(10, 3));
        System.out.println("Pembagian   : 21 / 2 = " + mtk.pembagian(21, 2));
        System.out.println("Modulus     : 21 % 2 = " + mtk.modulus(21, 2));
    }
}

