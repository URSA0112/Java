package lecture3_loop;

import java.util.Scanner;

public class PrimeNumb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Number: ");
        int input = sc.nextInt();
        boolean isPrime = true;
        int divider = 0 ;
        if(input <= 1 ){
            System.out.println("Can't be negative number or 1");
        }

        for (int i = 2; i < input; i++) {
            if (input % i == 0) {
                isPrime = false;
                System.out.println(i);
                divider = i;
                break;
            }
        }
        if (isPrime) {
            System.out.println(input + " is prime number");
        } else{
            System.out.println(input + " is NOT prime number X, divided by : " + divider);
        }
    }
}
