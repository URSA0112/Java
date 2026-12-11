package lecture2_conversion;
import java.util.Scanner;

public class Angid2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Дүн (₮):\nГишүүнчлэл:\n");
        int price = sc.nextInt();
        String memberShip = sc.nextLine().replaceAll("\\s+", "").trim().toLowerCase();
        int discount = switch (memberShip) {
            case "gold" -> 17;
            case "bronze" -> 5;
            default -> 0;
// check membership
        };
        int discountAmount = (int) (price * (discount / 100.0));
        int total = price - discountAmount;
        System.out.printf(
                """
                        Дүн (₮): %,d₮
                        Гишүүнчлэл: %s
                        Хөнгөлөлт : %d%%
                        Хасагдах : %,d₮
                        Төлөх дүн : %,d₮
                        """,
                price, memberShip, discount, discountAmount, total);

    }
}
