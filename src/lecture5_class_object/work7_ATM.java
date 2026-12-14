package lecture5_class_object;

import java.util.Scanner;

class ATM {
    private int pin = 1234;
    private int tryCount = 3;
    private long balance = 1000000;
    private int minBalance = 5000;

    boolean isBlocked() {
        return tryCount <= 0;
    }

    boolean checkPin(int pin) {
        if (tryCount <= 0) {
            System.out.println("Card blocked");
            return false;
        }
        if (this.pin == pin) {
            tryCount = 3;
            return true;
        }
        tryCount--;
        if (tryCount == 0) {
            System.out.println("Card blocked");
        } else {
            System.out.println("Буруу PIN. " + tryCount + " оролдлого үлдлээ");
        }
        return false;
    }


    void getBalance() {
        System.out.printf("Үлдэгдэл : %,d ₮ ", balance);
    }

    ;

    void withdraw(long amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount. Гүйлгээ амжилтгүй ");
            return;
        }
        if (amount > balance || balance - amount < minBalance) {
            System.out.print("Дансны үлдэгдэл хүрэлцэхгүй байна!");
            return;
        }
        balance -= amount;
        System.out.printf("%,d ₮ авлаа. Үлдэгдэл: %,d ₮", amount, balance);
    }

    ;

    void deposit(long amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount. Гүйлгээ амжилтгүй ");
            return;
        }
        balance += amount;
        System.out.printf("%,d ₮ авлаа.Үлдэгдэл: %,d ₮", amount, balance);
    }

    ;

}

public class work7_ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM obj = new ATM();

        while (!obj.isBlocked()) {
            System.out.print("Enter your PIN : ");
            int pin = sc.nextInt();

            if (obj.checkPin(pin)) {
                System.out.println("Successfully logged in 🟢");
                break;
            }
        }

        if (obj.isBlocked()) return;
        boolean exit = false;
        while (!exit) {
            System.out.print("\n1-Үлдэгдэл 2-Авах 3-Хийх 0-Гарах\n: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 0:
                    exit = true;
                    break;
                case 1:
                    obj.getBalance();
                    break;
                case 2:
                    System.out.print("Withdraw amount : ");
                    long amountCharge = sc.nextLong();
                    obj.withdraw(amountCharge);
                    break;
                case 3:
                    System.out.print("Deposit amount: ");
                    long amountSpend = sc.nextLong();
                    obj.deposit(amountSpend);
                    break;
                default:
                    System.out.println("Буруу сонголт хийсэн байна. (Invalid option)");
                    break;
            }
        }
    }
}