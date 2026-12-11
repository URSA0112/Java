package lecture1_basics;

import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Timer {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Total second:");
		int sec = sc.nextInt();
		LocalTime time = LocalTime.ofSecondOfDay(sec);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
		
		String formatted = time.format(formatter);
		System.out.println(formatted);
		sc.close();

	}
}
