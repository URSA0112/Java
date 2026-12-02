package loop;

import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        int oron = 0;
        int reversed = 0;
        int temp = 0;
        while (input != 0) {
            System.out.println("Too: " + input);
            while (input > 0) {
                int digit = input % 10;
                reversed = reversed * 10 + digit;
                oron++;
                input /= 10;
            }
            System.out.printf("%d оронтой, урвуу: %d\n", oron, reversed);
            input = sc.nextInt();
            oron = 0;
            reversed = 0;
        }
        System.out.println("Баяртай!");
    }
}
