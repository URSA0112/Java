package lecture5_class_object;

class Card {
    private final String cardNumber;
    private long balance;

    Card(String cardNumber) {
        this.cardNumber = cardNumber;
        this.balance = 2000;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public long getBalance() {
        return balance;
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
        Card card1 = new Card("0000 1111");
        Card card2 = new Card("0000 2222");
        Card card3 = new Card("0000 3333");

        System.out.printf("""
                ====== CARD 1 ======
                Картын дугаар: %s
                Анхны үлдэгдэл: %d₮
                """, card1.getCardNumber(), card1.getBalance());
// 1 = huuhed 2=Oyutan 3=Tom hun 4 = undur nastan
        card1.pay(1);
        card1.topUp(3000);
        card1.topUp(-100);

        System.out.printf("""
                
                ====== CARD 2 ======
                Картын дугаар: %s
                Анхны үлдэгдэл: %d₮
                """, card2.getCardNumber(), card2.getBalance());

        card2.pay(4);

        System.out.printf("""

                ====== CARD 3 ======
                Картын дугаар: %s
                Анхны үлдэгдэл: %d₮
                """, card3.getCardNumber(), card3.getBalance());

        card3.pay(3);
        card3.topUp(500);
        card3.pay(3);
        card3.topUp(-100);

    }
}