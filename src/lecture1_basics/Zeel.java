package lecture1_basics;

import java.util.Scanner;

public class Zeel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf(" Зээлийн дүн:\n жилийн хүү:\n хугацаа(сар):\n");

        double zeelDun = sc.nextDouble();
        double jiliinHuu = sc.nextDouble();
        int sar = sc.nextInt();

        double sariinHuu = (jiliinHuu / 100.0) / 12.0;
        double sariinTulbur = zeelDun * (sariinHuu * Math.pow(1 + sariinHuu, sar)) / (Math.pow(1 + sariinHuu, sar) - 1);

        long sariinTulburRounded = Math.round(sariinTulbur);
        long niitDun = sariinTulburRounded * sar;
        long niitHuu = niitDun - Math.round(zeelDun);

        System.out.printf("""
                        P: %,d₮
                        хүү: %.0f%%
                        Сар: %d
                        Сарын төлбөр: %,d₮
                        Нийт: %,d₮
                        Нийт хүү: %,d₮
                        """,
                Math.round(zeelDun), jiliinHuu, sar, sariinTulburRounded, niitDun, niitHuu);

        sc.close();
    }
}
