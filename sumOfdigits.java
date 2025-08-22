package Lec5;

import java.util.Scanner;
public class sumOfdigits
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so: ");
        int n = scanner.nextInt();
        
        int tong = 0;
        while(n > 0)
        {
            tong += n%10;
            n = n / 10;
        }
        System.out.println("Tong cac chu so la: " + tong);
    }
}