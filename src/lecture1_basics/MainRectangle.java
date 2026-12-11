package lecture1_basics;

import java.util.Scanner;

class Rectangle {
    double width;
    double height; // ene bol class

    // ene bol methoduud
    double area() {
        return width * height;
    }

    double perimeter() {
        return 2 * (width + height);
    }
}

public class MainRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Rectangle r1 = new Rectangle();
        System.out.print("1-р: ");
        r1.width = sc.nextDouble();
        r1.height = sc.nextDouble();

        Rectangle r2 = new Rectangle();
        System.out.print("2-р: ");
        r2.width = sc.nextDouble();
        r2.height = sc.nextDouble();

        double maxS = Math.max(r1.area(), r2.area());
        double maxP = Math.max(r1.perimeter(), r2.perimeter());
        System.out.printf("""
                        Талбай: r1 = %.1f, r2 = %.1f
                        Периметр: r1 = %.1f, r2 = %.1f
                        Их талбайтай: %.1f
                        Их Периметртэй: %.1f
                        """,
                r1.area(), r2.area(),
                r1.perimeter(), r2.perimeter(),
                maxS,
                maxP);

        sc.close();
    }
}
