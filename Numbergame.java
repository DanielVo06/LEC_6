package Lec5;

import java.util.Scanner;
import java.util.Random;

public class Numbergame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        int Songaunhien = rand.nextInt(100) + 1;
        int n;
        do {
            System.out.println("Nhap so ban doan(1-100)");
            n = scanner.nextInt();
            if (n > Songaunhien) {
                System.out.println("So ban doan lon hon so bi mat.");
            } else if (n < Songaunhien) {
                System.out.println("So ban doan nho hon so bi mat.");
            } else {
                System.out.println("Ban da doan dung!!!");
            }
        } while (n != Songaunhien);
    }
}
