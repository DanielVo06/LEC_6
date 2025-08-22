 package Lec5;

import java.util.Scanner;
public class veTamgiac
{
    public static void main(String[] args)
    {
        Scanner scanner =  new Scanner(System.in);
        int h;
        System.out.print("Nhap chieu cao: ");
        h = scanner.nextInt();
        
        for(int i = 1; i <= h; i++)
        {
            for(int j = 1; j <= i; j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}