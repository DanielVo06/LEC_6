package Lec5;
import java.util.Random;

public class Xucxac {
    public static void main(String[] args) {
        Random rand = new Random();
        int num1, num2;
        int count = 0;

        do {
            num1 = rand.nextInt(6) + 1;
            num2 = rand.nextInt(6) + 1;
            count++;
            System.out.println("Lan " + count + ": " + num1 + " va " + num2);
        } while (num1 != num2);

        System.out.println("Ban da do duoc doi sau " + count + " lan!");
    }
}
