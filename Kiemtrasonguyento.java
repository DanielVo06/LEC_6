package Lec5;
import java.util.Scanner;

public class Kiemtrasonguyento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so nguyen N (>1): ");
        int n = scanner.nextInt();

        if (n <= 1) {
            System.out.println("N phai lon hon 1!");
        } else {
            boolean isPrime = true;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(n + " la so nguyen to.");
            } else {
                System.out.println(n + " khong phai so nguyen to.");
            }
        }
        scanner.close();
    }
}
