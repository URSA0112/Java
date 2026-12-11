package lecture3_loop;

public class Climate {
    public static void main(String[] args) {
        byte[] daysTemp = {-18, -22, -25, -19, -15, -21, -12};
        String[] dayNames = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        int sum = 0;
        byte coldest = daysTemp[0];
        int coldestIndex = 0;
        for (int i = 0; i < daysTemp.length; i++) {
            sum += daysTemp[i];

            if (daysTemp[i] < coldest) {
                coldest = daysTemp[i];
                coldestIndex = i;
            }
        }

        double av = (double) sum / daysTemp.length;

        System.out.printf("Дундаж : %.1f°C\n", av);
        System.out.println("Хамгийн хүйтэн : " + dayNames[coldestIndex] + " " + coldest + "°C");
        System.out.println("Дунджаас дулаан 3 өдөр:");
        for (int i = 0; i < daysTemp.length; i++) {
            if (daysTemp[i] >= av) {
                System.out.println(dayNames[i] + " " + daysTemp[i] + "°C");
            }
        }


    }
}