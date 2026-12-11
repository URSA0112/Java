package lecture2_conversion;

import java.util.Scanner;

public class Register {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Регистр:");
        String register = sc.nextLine().trim().replaceAll("\\s+", "");
        if (register.length() != 11) {
            System.out.print("Буруу дугаар!");
        } else {
            String digits = register.replaceAll("\\D+", "");
            int year = Integer.parseInt(digits.substring(0, 2));
            int month = Integer.parseInt(digits.substring(2, 4));
            int day = Integer.parseInt(digits.substring(4, 6));

            if (month > 12) {
                month = month - 20;
                year = year + 2000;
            } else {
                year = year + 1900;
            }

            System.out.println("Төрсөн огноо: " + year + "-" + month + "-" + day);
        }
    }
}
