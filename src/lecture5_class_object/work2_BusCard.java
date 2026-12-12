package lecture5_class_object;

class Card {
    private final String cardNumber;
    private long balance;


    Card(String cardNumber, long balance) {

        this.cardNumber = cardNumber;
        this.balance = balance;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public long getBalance() {
            return balance;
    }

    void setter(){

    }
    public void pay(int userType) {
        String userName;
        int ticketPrice;

        switch (userType) {
            case 1 -> {
                userName = "Хүүхэд";
                ticketPrice = 500;
            }
            case 2 -> {
                userName = "Оюутан";
                ticketPrice = 1000;
            }
            case 3 -> {
                userName = "Том хүн";
                ticketPrice = 1500;
            }
            case 4 -> {
                userName = "Өндөр настан";
                ticketPrice = 0;
            }
            default -> {
                System.out.println("Буруу хэрэглэгчийн төрөл!");
                return;
            }
        }

        if (balance >= ticketPrice) {
            balance -= ticketPrice;
            System.out.printf(
                    "%s: %d₮ хасагдлаа. Үлдэгдэл: %d₮%n",
                    userName, ticketPrice, balance
            );
            return;
        }

        System.out.printf(
                "%s: Үлдэгдэл хүрэлцэхгүй! (%d₮ < %d₮)%n",
                userName, balance, ticketPrice
        );
    }

    public void topUp(long topUpAmount) {
        if (topUpAmount <= 0) {
            System.out.println("Буруу дүн: " + topUpAmount + " цэнэглэлт амжилтгүй !");
            return;
        }

        balance += topUpAmount;
        System.out.printf(
                "%d₮ цэнэглэлээ. Үлдэгдэл: %d₮%n",
                topUpAmount, balance
        );
    }
}

public class work2_BusCard {
    static void main() {
        Card card1 = new Card("0000 1211", 3400);



    }
}