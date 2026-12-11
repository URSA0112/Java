package lecture3_loop;

import java.util.Scanner;

public class Cinema {
    static void printer(boolean[][] seats, int available) {
        System.out.print(" ---- Сул Суудал(0) Захиалгатай суудал(1) ---- ");
        for (int i = 0; i < seats.length; i++) {
            System.out.print("\n" + (i + 1) + "  ");
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] ? "1 " : "0 ");
            }
        }
        System.out.print("\nСул Суудал: " + available);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean[][] seats = new boolean[5][8];
        int[][] ordered = new int[5][8];
        int available = 40;
        while (available > 0) {
            System.out.print("\nСуудал: ");
            int row = sc.nextInt();
            int col = sc.nextInt();
            if (row == 0 && col == 0) break;  // stop
            if ((row >= 1 && row < 6) && (col >= 1 && col < 9)) {
                if (seats[row - 1][col - 1]) {
                    System.out.println("Энэ суудал захиалагдсан байна !");
                    printer(seats, available);
                } else {
                    seats[row - 1][col - 1] = true;
                    System.out.print("Захиаллаа.");
                    available--;
                }
            }
        }
        sc.close();
    }
}
