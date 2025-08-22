package Lec5;
import java.util.Scanner;

public class Kiemtranhap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        do {
            System.out.print("Nhap so tu 1 den 10: ");
            n = scanner.nextInt();
            if(n < 1 || n > 10) {
                System.out.println("Loi! Vui long nhap lai.");
            }
        } while (n < 1 || n > 10); 

        System.out.println("Ban da nhap so: " + n);
    }
}
