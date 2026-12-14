public class Main {
    public static void main(String[] args) {
        MyTime t1 = new MyTime();
        System.out.println("Standart vaqt (t1): " + t1);

        MyTime t2 = new MyTime(14, 1, 9);
        System.out.println("Berilgan vaqt (t2): " + t2);

        System.out.println("Getterlar -> Hour: " + t2.getHour() + ", Minute: " + t2.getMinute() + ", Second: " + t2.getSecond());

        t2.setHour(23);
        t2.setMinute(59);
        t2.setSecond(59);
        System.out.println("Kun oxiri oldidan (t2): " + t2);
        System.out.println("nextSecond() dan keyin: " + t2.nextSecond());
        System.out.println("previousSecond() dan keyin: " + t2.previousSecond());

        MyTime t3 = new MyTime(23, 45, 30);
        System.out.println("\nt3 boshlang'ich: " + t3);
        System.out.println("nextMinute(): " + t3.nextMinute());

        MyTime t4 = new MyTime(23, 15, 10);
        System.out.println("t4 boshlang'ich: " + t4);
        System.out.println("nextHour(): " + t4.nextHour());

        MyTime t5 = new MyTime(0, 0, 0);
        System.out.println("t5 boshlang'ich: " + t5);
        System.out.println("previousMinute(): " + t5.previousMinute());

        MyTime t6 = new MyTime(0, 30, 0);
        System.out.println("t6 boshlang'ich: " + t6);
        System.out.println("previousHour(): " + t6.previousHour());

        System.out.println("\n--- Yaroqsiz qiymatlarni tekshirish ---");
        t1.setTime(25, 10, 5);
        t1.setHour(-1);
        t1.setMinute(60);
        t1.setSecond(75);
        System.out.println("Xatoliklardan keyin t1 holati: " + t1);
    }
}