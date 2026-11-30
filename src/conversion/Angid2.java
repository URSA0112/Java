package conversion;

import java.util.Locale;
import java.util.Scanner;

public class Angid2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int price = sc.nextInt();
        String memberShip = sc.nextLine().replaceAll("\\s+", "").trim().toLowerCase();
        int discount = 0;
// check membership
        switch (memberShip) {
            case "gold":
                discount = 17;
                break;
            case "bronze":
                discount = 5;
                break;
        }
        int discountAmount = (int) (price * (discount / 100.0));
        int total = price - discountAmount;
        System.out.printf(
                """
                        Дүн (₮): %,d
                        Гишүүнчлэл: %s
                        Хөнгөлөлт : %d%%
                        Хасагдах : %,d
                        Төлөх дүн : %,d
                        """,
                price, memberShip, discount, discountAmount, total);

    }
}
