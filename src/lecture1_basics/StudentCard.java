package lecture1_basics;

import java.util.Scanner;

public class StudentCard {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Your name:");
		String name = sc.nextLine();

		System.out.println("Your age:");
		int age = sc.nextInt();

		sc.nextLine();
		System.out.println("Professional:");
		String work = sc.nextLine();

		System.out.println("Your Score:");
		double score = sc.nextDouble();

		System.out.println("====== ОЮУТНЫ КАРТ ======");
		System.out.println("Нэр      : " + name);
		System.out.println("Нас      : " + age);
		System.out.println("Мэргэжил : " + work);
		System.out.println("Голч     : " + score);
		System.out.println("=========================");
		sc.close();
	}
}
