package lecture5_class_object;

class Phone {
    String brand;
    int battery;

    Phone(String brand, int battery) {
        this.brand = brand;
        if (battery >= 0 && battery <= 100) {
            this.battery = battery;
        } else {
            System.out.println("Цэнэг 0-100 хооронд байх ёстой! 0% гэж тохирууллаа.");
            this.battery = 0;
        }
    }

    void call(int min) {
        if (min <= 0) return;

        int neededBattery = min * 2;

        if (battery >= neededBattery) {
            battery -= neededBattery;
            System.out.println(min + " мин ярилаа. Цэнэг: " + battery + "%");
        } else {
            int actualMinutes = battery / 2;
            battery = 0;
            System.out.println("Цэнэг дууслаа: " + actualMinutes + " мин ярив");
        }
    }

    void charge(int min) {
        if (min <= 0) return;

        battery += min * 1;
        if (battery > 100) {
            battery = 100;
        }
        System.out.println("Цэнэглэлээ. Цэнэг: " + battery + "%");
    }

    boolean isLow() {
        return battery < 20;
    }
}

public class work3_Phone {
    public static void main(String[] args) {
        String phoneBrand = "iPhone";
        int battery = 50;
        Phone myPhone = new Phone(phoneBrand, battery);

        myPhone.call(10);
        myPhone.charge(80);
        myPhone.call(60);

        if (myPhone.isLow()) {
            System.out.println("Анхаар: Цэнэг 20%-иас бага байна!");
        }
    }
}
