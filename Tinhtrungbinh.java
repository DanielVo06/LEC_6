package Lec5;
import java.util.Scanner;

public class Tinhtrungbinh {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0, sum = 0, number;

        System.out.println("Nhap so (nhap 0 de dung):");
        while (true) {
            number = scanner.nextInt();
            if (number == 0) break;
            sum += number;
            count++;
        }

        if (count > 0) {
            double avg = (double) sum / count;
            System.out.println("Gia tri trung binh la: " + avg);
        } else {
            System.out.println("Khong co so nao de tinh trung binh.");
        }
    }
}
