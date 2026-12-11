package lecture2_conversion;

import java.util.Scanner;

public class TriangleType {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("a:");
        double a = Double.parseDouble(sc.nextLine());
        System.out.println("b:");
        double b = Double.parseDouble(sc.nextLine());
        System.out.println("c:");
        double c = Double.parseDouble(sc.nextLine());
        if (a > 0 && b > 0 && c > 0 && (a + b > c) && (a + c > b) && (b + c > a)) {
            System.out.println("---Гурвалжин үүснэ.---");
            String type;
            if (a == b && b == c) {
                type = ": Адил талт";
            } else if (a == b || b == c || a == c) {
                type = ": Адил хажуут";
            } else {
                type = ": Элдэв талт";
            }
            double max = Math.max(a, Math.max(b, c));
            boolean tegsh = false;
            if (max == a) {
                tegsh = (b * b + c * c == a * a);
            } else if (max == b) {
                tegsh =  (a * a + c * c == b * b);
            } else if (max == c) {
                tegsh = (a * a + b * b == c * c);
            }

            System.out.println(type + (tegsh ? ", тэгш өнцөгт гурвалжин" : " гурвалжин"));

        } else {
            System.out.println("Гурвалжин үүсэхгүй.");
        }
        sc.close();
    }
}
