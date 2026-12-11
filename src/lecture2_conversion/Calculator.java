package lecture2_conversion;
import java.util.Scanner;

public class Calculator {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Илэрхийлэл: ");
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("No input");
                return;
            }

            int indexA = input.indexOf(' ');
            int indexB= input.lastIndexOf(' ');

            double a = Double.parseDouble(input.substring(0, indexA));
            String operation = input.substring(indexA + 1, indexB);
            double b = Double.parseDouble(input.substring(indexB+ 1));
            double result = 0;
            switch (operation) {
                case "+":
                    result = a+b;
                    break;
                case "-":
                    result = a-b;
                    break;
                case "*":
                    result = a*b;
                    break;
                case "/":
                case "%":
                    if (b == 0) {
                        System.out.println("0-д хуваах боломжгүй!");
                    } else {
                        result = operation.equals("/") ? (a / b) : (a % b);
                    }

                    break;

                default:
                    System.out.println("Танихгүй оператор!");
            }
            System.out.println("= "+ result);
        }
    }
