package lecture2_conversion;

import java.util.Scanner;

public class Angid1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] inputArr = input.replaceAll("\\s+", "").split(";");
        int age = Integer.parseInt(inputArr[1]);
        String tetgeleg = "Хамрагдахгүй";
        double valueTet = Double.parseDouble(inputArr[2]);
        if (valueTet >= 3.5) {
            tetgeleg = "Хамрагдана";
        }

        System.out.printf("""
                Нэр : %s
                Нас : %s
                Голч : %.2f
                Тэтгэлэг : %s
                """, inputArr[0], age, valueTet, tetgeleg);
        sc.close();
    }
}
