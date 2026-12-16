package lecture5_class_object;
import java.util.Scanner;
class Time {
    int hour;
    int minute;
    int second;

    Time(int hour, int minute, int second) {
        if (hour >= 0 && hour < 24 && minute >= 0 && minute < 60 && second >= 0 && second < 60) {
            this.hour = hour;
            this.minute = minute;
            this.second = second;
        } else {
            this.hour = 0;
            this.minute = 0;
            this.second = 0;
        }
    }

    void addSeconds(int sec) {
        if (sec < 0) return;

        int totalSeconds = hour * 3600 + minute * 60 + second + sec;
        totalSeconds = totalSeconds % 86400;

        hour = totalSeconds / 3600;
        minute = (totalSeconds % 3600) / 60;
        second = totalSeconds % 60;
    }

    String format() {
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }
}

public class work4_Time {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Time t1 = new Time(0,0,0);
        int sec = sc.nextInt();
        t1.addSeconds(sec);
        System.out.println(t1.format());

    }
}
