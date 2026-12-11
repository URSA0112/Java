package lecture3_loop;

import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Too: ");
        int input = sc.nextInt();
        int oron = 0;
        int reversed = 0;
        String isPalindrome = "палиндром биш";
        while (input != 0) {
            System.out.println("Too: " + input);
            while (input > 0) {
                int digit = input % 10;
                reversed = reversed * 10 + digit;
                if (reversed == input) isPalindrome = "палиндром";
                oron++;
                input /= 10;
            }

            System.out.printf(" %d оронтой\n урвуу : %d\n %s\n", oron, reversed,isPalindrome);
            input = sc.nextInt();
            oron = 0;
            reversed = 0;
        }
        System.out.println("Баяртай!");
    }
}
