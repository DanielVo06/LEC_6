package Lec5;

import java.util.Scanner;
public class veHinhchunhat
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int chieuCao, chieuRong;
        System.out.print("Nhap chieu cao: ");
        chieuCao = scanner.nextInt();
        System.out.print("Nhap chieu rong: ");
        chieuRong = scanner.nextInt();
        for(int i = 0; i < chieuCao; i++)
        {
            for(int j = 0; j < chieuRong; j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}