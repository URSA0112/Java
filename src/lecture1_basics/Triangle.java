package lecture1_basics;

import java.util.Scanner;

public class Triangle {

	public static void main(String[] args) {
		System.out.println("a b c : ");
		Scanner sc = new Scanner(System.in);
		double a = sc.nextDouble();
		double b = sc.nextDouble();
		double c = sc.nextDouble();
		double p,s, S;
		
		if (a + b > c && a + c > b && b + c > a) {
			
			p = (a + b + c) / 2.0;
			s = p * (p - a) * (p - b) * (p - c);
			S = Math.sqrt(s);

			System.out.println(p);
			System.out.println(s);
		} else {
			System.out.println("NOT A TRIANGLE");
		}
		sc.close();

	}

}
