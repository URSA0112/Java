package lecture5_class_object;

import java.util.Scanner;

class Rectangle {
    private double width;
    private double height;

     Rectangle(double width, double height) {
        if(width < 0 || height < 0){
            System.out.print("Буруу хэмжээ: " + width + " " + height + " → 1.0 болголоо");
            width = 1.0;
            height = 1.0;
        }
        this.width = width;
        this.height = height;
    }

    double area() {
        return width * height;
    }

    double perimeter() {
        return 2 * (width + height);
    }

    boolean isSquare() {
        return width == height;
    }

    void printInfo() {
        System.out.printf("""
                Area : %.2f
                Perimeter : %.2f
                isSquare : %b""", area(), perimeter(), isSquare());
    }
}

public class work1_Rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("1 mur zaitai bichne uu!\nwidth height : ");
        double width = sc.nextDouble();
        double height = sc.nextDouble();
        Rectangle rectangle = new Rectangle(width, height);

        rectangle.printInfo();
    }
}
