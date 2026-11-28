package first_package;

import java.util.Scanner;
import java.math.RoundingMode;

public class shop {
	public static void main(String[] args) {
		System.out.println(
				"1.Барааны нэр, 2.Нэгж үнэ , 3.Тоо ширхэг , 4.Хөнгөлөлт (hoorondoo 1 hooson zaitai oruulna uu!) : ");
		Scanner sc = new Scanner(System.in);
		String item = sc.next();
		int price = sc.nextInt();
		int quantity = sc.nextInt();
		int discountAmount = sc.nextInt();

		int total = price * quantity;
		double discount = total * (discountAmount / 100.0);
		double nuat = (total - discount) * 0.1;
		double finalAmount = (total - (nuat + discount));
		
		System.out.println("------ " + item + " ------");
		System.out.println("Нийт үнэ   : " + Math.round(total));
		System.out.println("Хөнгөлөлт  : " + Math.round(discount));
		System.out.println("НӨАТ (10%) : " + Math.round(nuat));
		System.out.println("Төлөх дүн  : " + Math.round(finalAmount));
		System.out.println("=========================");
		sc.close();

	}
}
