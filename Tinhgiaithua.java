package Lec5;

import java.util.Scanner;

public class Tinhgiaithua {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so: ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("ERROR!!!");
        } else {
            long giaithua = 1;
            for (int i = n; i >= 1; i--) {
                giaithua = giaithua * i;
            }
            System.out.println("Giai thua cua " + n + " la: " + giaithua);
        }
    }
}
