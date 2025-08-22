package Lec5;

import java.util.Scanner;

public class sumOfnumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        int sum = 0;
        System.out.println("Nhap so nguyen duong: ");
        n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        System.out.println("Tong cac so tu 1 den " + n + " la: " + sum);
    }
}