package Lec5;

import java.util.Scanner;

public class Bangcuuchuong {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.println("Nhap mot so nguyen tu 2 den 9: ");
        n = scanner.nextInt();

        if ((n < 2) || (n > 9)) {
            System.out.println("ERROR!!!");
        } else {
            System.out.println("Bang cuu chuong " + n + ": ");
            for (int i = 1; i <= 10; i++) {
                System.out.println(n + " x " + i + " = " + (n * i));
            }
        }
    }
}
