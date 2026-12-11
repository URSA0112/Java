package lecture1_basics;

import java.util.Scanner;

public class SumReverse {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Digit : ");
		int n = sc.nextInt();

		int sum = 0, rev;
		int a, b, c, d;
		a = n / 1000;
		b = (n / 100) % 10;
		c = (n / 10) % 10;
		d = n % 10;
		rev = (((d * 10) + c) * 10 + b) * 10 + a;
		sum = a + b + c + d;
		System.out.println("Тоо : " + n);
		System.out.println("Нийлбэр : " + sum);
		System.out.println("Урвуу :" + rev);

	}
}
