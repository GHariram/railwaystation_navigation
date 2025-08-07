
import java.util.*;

class sw {
    public static void main(String[] args) {
        System.out.println("          press number             ");
        System.out.println("1.hotel");
        System.out.println("2.restroom");
        System.out.println("3.lockerroom");
        System.out.println("4.police station");
        System.out.println("5.drinking water");
        Scanner sc = new Scanner(System.in);
        int distance = sc.nextInt();
        String monthString = "";
        String time = "";
        switch (distance) {

            case 1:
                monthString = "the distance is 180 Meter";1
                time = "the time taken for reacher your destination is 3 minutes";
                break;
            case 2:
                monthString = "the distance is 98 Meter";
                time = "the time taken for reacher your destination is 2  minutes";
                break;
            case 3:
                monthString = "the distance is 93 Meter";
                time = "the time taken for reacher your destination is 2 minutes";
                break;
            case 4:
                monthString = "the distance is 106 Meter";
                time = "the time taken for reacher your destination is 2 minutes";
                break;
            case 5:
                monthString = "the distance is 30 Meter";
                time = "the time taken for reacher your destination is 1 minutes";
                break;
            default:
                System.out.println("not found!");
                System.out.println("");
                System.out.println("");

        }
        System.out.println("");
        System.out.println("");

        System.out.println(monthString);
        System.out.println(time);

        System.out.println("");
        System.out.println("------------------------------Lets Start------------------------------------");

    }
}